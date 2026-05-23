package io.github.szabolcs5.cars.dao.jpa;

import io.github.szabolcs5.cars.dao.UserDao;
import io.github.szabolcs5.cars.model.User;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Collection;

@Repository
@Profile("jpa")
public interface UserJpaDao extends UserDao, JpaRepository<User, Long> {
    @Modifying
    @Transactional
    @Query("update User set lastViewedAt = ?1 where id = ?2")
    void updateByLastViewedAt(Timestamp lastViewedAt, Long id);

    @Modifying
    @Transactional
    @Query("update User set lastModifiedAt = ?1 where id = ?2")
    void updateByLastModifiedAt(Timestamp lastModifiedAt, Long id);

    Collection<User> findByLastModifiedAt(Date date);
}
