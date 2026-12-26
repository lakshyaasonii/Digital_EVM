package com.example.digital_evm.RequestClasses;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = "adharNumber is required for authentication!!")
    @Pattern(regexp = "^[0-9]{12}$", message = "adharNumber should contains only numeric value and having length 12!!")
    private String adharNumber;

    @NotBlank(message = "Password is required for authentication!1")
    private String password;
}
