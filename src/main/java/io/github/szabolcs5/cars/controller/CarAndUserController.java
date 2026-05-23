package io.github.szabolcs5.cars.controller;

import io.github.szabolcs5.cars.controller.exception.NotFoundException;
import io.github.szabolcs5.cars.dao.CarDao;
import io.github.szabolcs5.cars.dao.UserDao;
import io.github.szabolcs5.cars.dto.incoming.CarCreationDto;
import io.github.szabolcs5.cars.dto.outgoing.CarDetailsDto;
import io.github.szabolcs5.cars.dto.outgoing.CarReducedDto;
import io.github.szabolcs5.cars.mapper.CarMapper;
import io.github.szabolcs5.cars.mapper.UserMapper;
import io.github.szabolcs5.cars.model.Car;
import io.github.szabolcs5.cars.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/user/{userId}/cars")
public class CarAndUserController {
    @Autowired
    CarDao carDao;

    @Autowired
    UserDao userDao;

    @Autowired
    CarMapper carMapper;

    @Autowired
    UserMapper userMapper;

    @GetMapping
    public Collection<CarReducedDto> findCars(@PathVariable("userId") Long userId) {
        User user = userDao.findById(userId).orElseThrow(NotFoundException::new);
        return carMapper.modelsToReducedDtos(user.getCars());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarDetailsDto createCar(@PathVariable("userId") Long userId, @RequestBody @Valid
            CarCreationDto carCreationDto) {
        User user = userDao.findById(userId).orElseThrow(NotFoundException::new);
        Car car = carMapper.dtoToModel(carCreationDto);
        user.getCars().add(car);
        user = userDao.saveAndFlush(user);
        List updatedCars = new ArrayList(user.getCars());
        return carMapper.modelToDetailsDto((Car) updatedCars.get(updatedCars.size() - 1));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCar(@PathVariable("userId") Long userId, @PathVariable("id") Long id) {
        User user = userDao.findById(userId).orElseThrow(NotFoundException::new);
        Collection<Car> updatedCars = user.getCars()
                .stream()
                .filter(car -> !car.getId().equals(id))
                .collect(Collectors.toList());
        user.setCars(updatedCars);
        userDao.saveAndFlush(user);
    }
}
