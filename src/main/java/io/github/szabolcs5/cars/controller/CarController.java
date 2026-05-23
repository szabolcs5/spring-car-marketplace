package io.github.szabolcs5.cars.controller;

import io.github.szabolcs5.cars.controller.exception.NotFoundException;
import io.github.szabolcs5.cars.dao.CarDao;
import io.github.szabolcs5.cars.dto.incoming.CarCreationDto;
import io.github.szabolcs5.cars.dto.incoming.CarUpdateDto;
import io.github.szabolcs5.cars.dto.outgoing.CarDetailsDto;
import io.github.szabolcs5.cars.dto.outgoing.CarReducedDto;
import io.github.szabolcs5.cars.mapper.CarMapper;
import io.github.szabolcs5.cars.model.Car;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Collection;

@RestController
@RequestMapping("/cars")
public class CarController {
    @Autowired
    private CarDao carDao;

    @Autowired
    private CarMapper carMapper;

    @GetMapping
    public Collection<CarReducedDto> findCars(@RequestParam(value = "modifiedSince", required = false) Date date,
                                              @RequestParam(value = "city", required = false) String city) {
        Collection<Car> cars;
        if (city != null && !city.isEmpty()) {
            cars = carDao.findByCity(city);
            return carMapper.modelsToReducedDtos(cars);
        } else {
            if (date != null) {
                cars = carDao.findByLastModifiedAt(date);
                return carMapper.modelsToReducedDtos(cars);
            } else {
                cars = carDao.findAll();
                return carMapper.modelsToReducedDtos(cars);
            }
        }
    }

    @GetMapping("/{carId}")
    public CarDetailsDto findCarById(@PathVariable("carId") Long carId) {
        Car car = carDao.findById(carId).orElseThrow(NotFoundException::new);
        carDao.updateByLastViewedAt(Timestamp.valueOf(LocalDateTime.now()), carId);
        return carMapper.modelToDetailsDto(car);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarDetailsDto createCar(@RequestBody @Valid CarCreationDto dto) {
        Car car = carMapper.dtoToModel(dto);
        car = carDao.saveAndFlush(car);
        return carMapper.modelToDetailsDto(car);
    }

    @PutMapping("/{carId}")
    public CarDetailsDto updateCar(@PathVariable("carId") Long carId, @RequestBody @Valid CarUpdateDto dto) {
        Car car = carDao.findById(carId).orElseThrow(NotFoundException::new);
        car = carMapper.updateModelByDto(dto, car);
        carDao.saveAndFlush(car);
        carDao.updateByLastModifiedAt(Timestamp.valueOf(LocalDateTime.now()), carId);
        return carMapper.modelToDetailsDto(car);
    }

    @DeleteMapping("/{carId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCar(@PathVariable("carId") Long carId) {
        carDao.deleteById(carId);
    }
}
