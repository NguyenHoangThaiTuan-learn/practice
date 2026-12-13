package com.example.backend.dto.response;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.validation.constraints.*;

import com.example.backend.common.Gender;
import com.example.backend.dto.request.AddressRequest;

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
public class AccountResponse implements Serializable {

    private String username;

    private String email;

    private String fullName;

    private String phoneNumber;

    private LocalDate dateOfBirth;

    private AddressRequest address;

    private Gender gender;
}
