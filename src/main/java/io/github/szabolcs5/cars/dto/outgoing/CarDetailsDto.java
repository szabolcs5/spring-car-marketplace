package io.github.szabolcs5.cars.dto.outgoing;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class CarDetailsDto {
    private Long id;
    private String city;
    private Integer numberOfVehicleOwners;
    private String make;
    private String model;
    private Double price;
    private Timestamp lastViewedAt;
    private Timestamp lastModifiedAt;
}
