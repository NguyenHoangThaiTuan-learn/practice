package com.example.backend.dto.request;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class AddressRequest implements Serializable {
    @NotBlank(message = "Street must not be empty")
    private String street;

    @NotBlank(message = "City must not be empty")
    private String city;

    @NotBlank(message = "State must not be empty")
    private String state;

    @NotBlank(message = "Zip code must not be empty")
    @Pattern(regexp = "^\\d{5,}$", message = "Zip code must contain at least 5 digits")
    private String zipCode;
}
