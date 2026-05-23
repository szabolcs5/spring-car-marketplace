package io.github.szabolcs5.cars.dto.incoming;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PositiveOrZero;
import javax.validation.constraints.Size;

@Data
public class CarCreationDto {
    @NotEmpty
    @Size(max = 255)
    private String make;

    @NotEmpty
    @Size(max = 255)
    private String model;

    @NotEmpty
    @Size(max = 255)
    private String city;

    @PositiveOrZero
    private Integer numberOfVehicleOwners;

    @NotNull
    @PositiveOrZero
    private Double price;
}
