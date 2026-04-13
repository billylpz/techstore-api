package com.billy.techstore.user.service;

import org.springframework.data.domain.Pageable;

import com.billy.techstore.security.dto.RegisterRequest;
import com.billy.techstore.shared.dto.PageResponseDto;
import com.billy.techstore.shared.interfaces.CommonService;
import com.billy.techstore.user.dto.PasswordChangeRequestDto;
import com.billy.techstore.user.dto.UserDto;

public interface UserService extends CommonService<UserDto> {
    UserDto register(RegisterRequest request);
    PageResponseDto<UserDto> findByNameOrLastname(String term, Pageable pageable);
    void changePassword(PasswordChangeRequestDto request);
}
