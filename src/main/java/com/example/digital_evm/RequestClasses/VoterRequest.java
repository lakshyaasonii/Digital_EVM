package com.example.digital_evm.RequestClasses;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoterRequest { //Request DTO to register Voter

    @NotBlank(message = "Name is required!!")
    private String name;

    @Min(value = 18, message = "Age should be greater than or equal to 18!!")
    @Max(value = 60, message = "Age must be less than or equal to 60!!")
    private int age;

    @NotBlank(message = "Gender is required!!")
    private String gender;

    @NotBlank(message = "adharNumber is considered as your unique identification key so it should not be null!!")
    @Pattern(regexp = "^[0-9]{12}$", message = "adharNumber should contains only numeric value and having length 12!!")
    private String adharNumber;

    @NotBlank(message = "password is required")
    private String password;
}
