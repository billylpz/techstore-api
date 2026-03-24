package com.billy.techstore.shared.mapper;

import org.mapstruct.Mapper;

import com.billy.techstore.user.dto.UserDto;
import com.billy.techstore.user.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper extends BaseMapper<User,UserDto>{

}
