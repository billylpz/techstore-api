package com.billy.techstore.user.dto;

import java.time.LocalDateTime;
import com.billy.techstore.shared.dto.CommonDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto extends CommonDto {
    @NotBlank
    private String lastname;

    @NotBlank
    private String username;

    @Email
    private String email;
    private Boolean active;
    private LocalDateTime createdAt;
}
