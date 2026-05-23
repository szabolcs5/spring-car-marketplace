package io.github.szabolcs5.cars.dto.outgoing;

import lombok.Data;

@Data
public class CarReducedDto {
    private Long id;
    private String make;
    private String model;
    private String city;
    private Double price;
}
