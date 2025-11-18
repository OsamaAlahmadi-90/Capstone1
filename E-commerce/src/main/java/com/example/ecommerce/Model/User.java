package com.example.ecommerce.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message = "id cannot be empty")
    private String id;

    @NotEmpty(message = "username cannot be empty ")
    @Size(min = 6, message = "username must be more than 5")
    private String username;

    @NotEmpty(message = "password cannot be empty")
    @Size(min = 7, message = "password must be more than 6 characters")
    @Pattern(regexp = "^[A-Za-z0-9]+$", message = "Password can only contain characters and digits")
    private String password;

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "email must be valid")
    private String email;

    @NotEmpty(message = "Role cannot be empty")
    @Pattern(regexp = "(?i)^(Admin|Customer)$")
    private String role;

    @NotNull(message = "Balance must not be null")
    @Positive(message = "Balance must be positive")
    private Double balance;
}
