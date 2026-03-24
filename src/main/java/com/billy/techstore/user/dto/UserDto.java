package com.billy.techstore.user.dto;

import java.time.LocalDateTime;


import lombok.Data;

@Data
public class UserDto {
    private String name;
    private String lastname;
    private String username;
    private String email;
    private Boolean active;
    private LocalDateTime createdAt;
}
