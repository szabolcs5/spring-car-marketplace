package io.github.szabolcs5.cars.dao.memory;

import io.github.szabolcs5.cars.dao.CarDao;
import io.github.szabolcs5.cars.model.Car;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
@Profile("mem")
@Slf4j
public class CarMemDao implements CarDao {
    private static final Map<Long, Car> ENTITIES = new ConcurrentHashMap<>();
    private static final AtomicLong ID_GENERATOR = new AtomicLong();

    @Override
    public Car saveAndFlush(Car car) {
        if (Objects.isNull(car.getId())) {
            Long id = ID_GENERATOR.incrementAndGet();
            car.setId(id);
            ENTITIES.put(id, car);
            log.info("Car created!");
        } else {
            ENTITIES.replace(car.getId(), car);
            log.info("Car updated!");
        }
        return car;
    }

    @Override
    public Optional<Car> findById(Long id) {
        return Optional.of(ENTITIES.get(id));
    }

    @Override
    public void deleteById(Long id) {
        ENTITIES.remove(id);
        log.info("Car deleted!");
    }

    @Override
    public void updateByLastViewedAt(Timestamp lastViewedAt, Long id) {

    }

    @Override
    public void updateByLastModifiedAt(Timestamp lastModifiedAt, Long id) {

    }


    @Override
    public Collection<Car> findAll() {
        log.trace("Returned the collection of the cars!");
        return ENTITIES.values();
    }

    @Override
    public Collection<Car> findByCity(String city) {
        Collection<Car> cars = ENTITIES
                .values()
                .stream()
                .filter(car -> car.getCity().equals(city))
                .collect(Collectors.toCollection(ArrayList::new));
        log.info("Returning cars with the same city value!");
        return cars;
    }

    @Override
    public Collection<Car> findByLastModifiedAt(Date date) {
        return null;
    }
}
