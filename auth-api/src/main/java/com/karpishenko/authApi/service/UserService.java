package com.karpishenko.authApi.service;

import com.karpishenko.authApi.dto.TokenDto;
import com.karpishenko.authApi.dto.UserCreateDto;
import com.karpishenko.authApi.dto.UserLoginDto;
import com.karpishenko.authApi.entity.UserEntity;
import com.karpishenko.authApi.mapper.UserMapper;
import com.karpishenko.authApi.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepo userRepo;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public void save(UserCreateDto userCreateDto) {
        if (userRepo.existsByEmail(userCreateDto.getEmail())) {
            throw new IllegalArgumentException(
                    "User with email " + userCreateDto.getEmail() + " already exists"
            );
        }

        UserEntity user = userMapper.fromUserDto(userCreateDto);
        user.setPasswordHash(passwordEncoder.encode(userCreateDto.getPassword()));
        userRepo.save(user);
    }

    public TokenDto login(UserLoginDto userLoginDto) {
        UserEntity user = userRepo.findByEmail(userLoginDto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException(
                        "User with email " + userLoginDto.getEmail() + " not found"
                ));

        if (!passwordEncoder.matches(userLoginDto.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Password does not match");
        }

        return new TokenDto(jwtService.generateToken(user.getEmail()));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepo.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));

        return new User(
                user.getEmail(),
                user.getPasswordHash(),
                Collections.singleton(new SimpleGrantedAuthority("ROLE_USER"))
        );
    }
}
