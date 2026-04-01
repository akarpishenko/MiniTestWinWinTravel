package com.karpishenko.authApi.mapper;

import com.karpishenko.authApi.dto.UserCreateDto;
import com.karpishenko.authApi.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserEntity fromUserDto(UserCreateDto userCreateDto) {
        UserEntity user = new UserEntity();
        user.setEmail(userCreateDto.getEmail());
        return user;
    }
}
