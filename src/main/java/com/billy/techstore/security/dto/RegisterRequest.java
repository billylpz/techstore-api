package com.billy.techstore.security.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank
    @Size(min = 2)
    private String name;

    @NotBlank
    @Size(min = 2)
    private String lastname;

    @NotBlank
    @Size(min = 2)
    private String username;

    @NotBlank
    private String password;

    @NotBlank
    @Email
    private String email;
}
