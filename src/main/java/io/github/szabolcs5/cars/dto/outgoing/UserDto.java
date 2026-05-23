package io.github.szabolcs5.cars.dto.outgoing;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private Timestamp lastViewedAt;
    private Timestamp lastModifiedAt;
}
