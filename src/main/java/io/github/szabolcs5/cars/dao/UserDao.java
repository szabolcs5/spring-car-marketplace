package io.github.szabolcs5.cars.dao;

import io.github.szabolcs5.cars.model.User;

import java.sql.Date;
import java.util.Collection;

public interface UserDao extends Dao<User> {
    Collection<User> findByFullName(String fullName);

    Collection<User> findByEmail(String email);

    Collection<User> findByLastModifiedAt(Date date);
}
