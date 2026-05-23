package io.github.szabolcs5.cars.mapper;

import io.github.szabolcs5.cars.dto.incoming.UserCreationDto;
import io.github.szabolcs5.cars.dto.incoming.UserUpdateDto;
import io.github.szabolcs5.cars.dto.outgoing.UserDto;
import io.github.szabolcs5.cars.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.Collection;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto modelToDto(User model);

    Collection<UserDto> modelsToDtos(Collection<User> model);

    @Mapping(target = "id", ignore = true)
    User dtoToModel(UserCreationDto dto);

    @Mapping(target = "id", ignore = true)
    User updateModelByDto(UserUpdateDto dto, @MappingTarget User model);
}
