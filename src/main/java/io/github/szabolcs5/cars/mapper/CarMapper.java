package io.github.szabolcs5.cars.mapper;

import io.github.szabolcs5.cars.dto.incoming.CarCreationDto;
import io.github.szabolcs5.cars.dto.incoming.CarUpdateDto;
import io.github.szabolcs5.cars.dto.outgoing.CarDetailsDto;
import io.github.szabolcs5.cars.dto.outgoing.CarReducedDto;
import io.github.szabolcs5.cars.model.Car;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.Collection;

@Mapper(componentModel = "spring")
public interface CarMapper {
    CarReducedDto modelToReducedDto(Car model);

    CarDetailsDto modelToDetailsDto(Car model);

    @Mapping(target = "id", ignore = true)
    Car dtoToModel(CarCreationDto dto);

    @Mapping(target = "id", ignore = true)
    Car updateModelByDto(CarUpdateDto dto, @MappingTarget Car model);

    Collection<CarReducedDto> modelsToReducedDtos(Collection<Car> models);
}
