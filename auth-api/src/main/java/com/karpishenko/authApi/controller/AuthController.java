package com.karpishenko.authApi.controller;

import com.karpishenko.authApi.dto.TokenDto;
import com.karpishenko.authApi.dto.UserCreateDto;
import com.karpishenko.authApi.dto.UserLoginDto;
import com.karpishenko.authApi.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody UserCreateDto userCreateDto) {
        userService.save(userCreateDto);
    }


    @PostMapping("/login")
    public TokenDto login(@Valid @RequestBody UserLoginDto userLoginDto) {

        return userService.login(userLoginDto);
    }
}
