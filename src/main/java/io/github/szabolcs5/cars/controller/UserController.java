package io.github.szabolcs5.cars.controller;

import io.github.szabolcs5.cars.controller.exception.BadRequestException;
import io.github.szabolcs5.cars.controller.exception.NotFoundException;
import io.github.szabolcs5.cars.dao.UserDao;
import io.github.szabolcs5.cars.dto.incoming.UserCreationDto;
import io.github.szabolcs5.cars.dto.incoming.UserUpdateDto;
import io.github.szabolcs5.cars.dto.outgoing.UserDto;
import io.github.szabolcs5.cars.mapper.UserMapper;
import io.github.szabolcs5.cars.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Collection;

@Slf4j
@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserDao userDao;

    @Autowired
    private UserMapper userMapper;

    @GetMapping
    public Collection<UserDto> findUsers(@RequestParam(value = "fullName", required = false) String fullName) {
        Collection<User> users;
        if (fullName != null && !fullName.isEmpty()) {
            users = userDao.findByFullName(fullName);
            return userMapper.modelsToDtos(users);
        }
        users = userDao.findAll();
        return userMapper.modelsToDtos(users);
    }

    @GetMapping("/{userId}")
    public UserDto findUserById(@PathVariable("userId") Long userId) {
        User user = userDao.findById(userId).orElseThrow(NotFoundException::new);
        userDao.updateByLastViewedAt(Timestamp.valueOf(LocalDateTime.now()), userId);
        return userMapper.modelToDto(user);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto createUser(@RequestBody @Valid UserCreationDto dto) {
        User user = userMapper.dtoToModel(dto);

        if (!userDao.findByEmail(user.getEmail()).isEmpty()) {
            throw new BadRequestException();
        }
        user = userDao.saveAndFlush(user);
        return userMapper.modelToDto(user);
    }

    @PutMapping("/{userId}")
    public UserDto updateUser(@PathVariable("userId") Long userId, @RequestBody @Valid UserUpdateDto dto) {
        userDao.findById(userId).orElseThrow(NotFoundException::new);
        User fromDto = new User();
        userMapper.updateModelByDto(dto, fromDto);
        fromDto.setId(userId);
        if (!userDao.findByEmail(fromDto.getEmail()).isEmpty()) {
            throw new BadRequestException();
        }
        userDao.saveAndFlush(fromDto);
        userDao.updateByLastModifiedAt(Timestamp.valueOf(LocalDateTime.now()), userId);
        return userMapper.modelToDto(fromDto);

    }

    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable("userId") Long userId) {
        userDao.deleteById(userId);
    }
}
