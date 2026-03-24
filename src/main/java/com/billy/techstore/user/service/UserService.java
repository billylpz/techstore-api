package com.billy.techstore.user.service;

import com.billy.techstore.security.dto.RegisterRequest;
import com.billy.techstore.shared.interfaces.CommonService;
import com.billy.techstore.user.dto.UserDto;

public interface UserService extends CommonService<UserDto> {
    UserDto register(RegisterRequest request);

}
