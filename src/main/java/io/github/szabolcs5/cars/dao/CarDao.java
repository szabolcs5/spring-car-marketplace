package io.github.szabolcs5.cars.dao;

import io.github.szabolcs5.cars.model.Car;

import java.sql.Date;
import java.util.Collection;

public interface CarDao extends Dao<Car> {
    Collection<Car> findByCity(String city);

    Collection<Car> findByLastModifiedAt(Date date);
}
