package io.github.szabolcs5.cars.dto.incoming;

import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
public class UserUpdateDto {
    @NotEmpty
    private String fullName;

    @NotEmpty
    private String password;

    @NotNull
    @Email
    private String email;
}
