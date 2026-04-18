package com.billy.techstore.order.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.billy.techstore.user.dto.UserDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderDto {

    private Long id;

    private UserDto user;

    private Long userId;

    @NotBlank
    private String name;

    @NotBlank
    private String lastname;

    @NotBlank
    private String document;
    
    @NotBlank
    private String email;

    @NotBlank
    private String phoneNumber;

    @NotBlank
    private String shippingAddress;

    @NotBlank
    private String shippingDistrict;

    @NotBlank
    private String shippingCity;

    private String shippingAditionalInfo;

    private LocalDateTime createdAt;

    @NotNull
    private List<OrderItemDto> orderItems = new ArrayList<>();

    @NotNull
    @Min(10)
    private Double totalAmount;

}
