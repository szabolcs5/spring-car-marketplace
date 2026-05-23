package io.github.szabolcs5.cars.dao.memory;

import io.github.szabolcs5.cars.dao.UserDao;
import io.github.szabolcs5.cars.model.User;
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
public class UserMemDao implements UserDao {
    private static final Map<Long, User> ENTITIES = new ConcurrentHashMap<>();
    private static final AtomicLong ID_GENERATOR = new AtomicLong();

    @Override
    public User saveAndFlush(User user) {
        if (Objects.isNull(user.getId())) {
            Long id = ID_GENERATOR.incrementAndGet();
            user.setId(id);
            ENTITIES.put(id, user);
            log.info("User created!");
        } else {
            ENTITIES.replace(user.getId(), user);
            log.info("User updated!");
        }
        return user;
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.of(ENTITIES.get(id));
    }

    @Override
    public Collection<User> findAll() {
        log.trace("Returned the collection of the users!");
        return ENTITIES.values();
    }

    @Override
    public Collection<User> findByFullName(String fullName) {
        Collection<User> users = ENTITIES
                .values()
                .stream()
                .filter(user -> user.getFullName().equals(fullName))
                .collect(Collectors.toCollection(ArrayList::new));
        log.info("Returning users by username ({}) value!", fullName);
        return users;
    }

    @Override
    public Collection<User> findByEmail(String email) {
        Collection<User> users = ENTITIES
                .values()
                .stream()
                .filter(user -> user.getEmail().equals(email))
                .collect(Collectors.toCollection(ArrayList::new));
        log.info("Returning users by email ({}) value!", email);
        return users;
    }

    @Override
    public Collection<User> findByLastModifiedAt(Date date) {
        return null;
    }

    @Override
    public void deleteById(Long id) {
        ENTITIES.remove(id);
        log.info("User deleted!");
    }

    @Override
    public void updateByLastViewedAt(Timestamp lastViewedAt, Long id) {

    }

    @Override
    public void updateByLastModifiedAt(Timestamp lastModifiedAt, Long id) {

    }

}
