package io.github.szabolcs5.cars.dao;

import io.github.szabolcs5.cars.model.BaseEntity;

import java.sql.Timestamp;
import java.util.Collection;
import java.util.Optional;

public interface Dao<T extends BaseEntity> {
    T saveAndFlush(T entity);

    Collection<T> findAll();

    Optional<T> findById(Long id);

    void deleteById(Long id);

    void updateByLastViewedAt(Timestamp lastViewedAt, Long id);

    void updateByLastModifiedAt(Timestamp lastModifiedAt, Long id);
}
