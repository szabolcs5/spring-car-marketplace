package io.github.szabolcs5.cars.dto.incoming;

import io.github.szabolcs5.cars.model.Car;
import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Collection;

@Data
public class UserCreationDto {
    @NotEmpty
    private String fullName;

    @NotEmpty
    private String password;

    @NotNull
    @Email
    private String email;

    private Collection<Car> cars;
}
