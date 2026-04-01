package com.karpishenko.authApi.serviceTest;

import com.karpishenko.authApi.dto.UserCreateDto;
import com.karpishenko.authApi.entity.UserEntity;
import com.karpishenko.authApi.mapper.UserMapper;
import com.karpishenko.authApi.repo.UserRepo;
import com.karpishenko.authApi.service.JWTService;
import com.karpishenko.authApi.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepo userRepo;
    @Mock
    private UserMapper userMapper;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JWTService jwtService;

    @InjectMocks
    private UserService userService;

    @Test
    public void shouldSaveNewUserSuccessfully() {
        UserCreateDto dto = new UserCreateDto();
        dto.setEmail("test@test.com");
        dto.setPassword("12345");

        UserEntity mappedUser = new UserEntity();
        mappedUser.setEmail("test@test.com");

        when(userRepo.existsByEmail("test@test.com")).thenReturn(false);
        when(userMapper.fromUserDto(dto)).thenReturn(mappedUser);
        when(passwordEncoder.encode("12345")).thenReturn("encodedPassword");

        userService.save(dto);

        verify(userRepo).save(mappedUser);
    }

    @Test
    public void shouldHashPasswordBeforeSavingUser() {
        UserCreateDto dto = new UserCreateDto();
        dto.setEmail("test@test.com");
        dto.setPassword("12345");

        UserEntity mappedUser = new UserEntity();
        mappedUser.setEmail("test@test.com");

        when(userRepo.existsByEmail("test@test.com")).thenReturn(false);
        when(userMapper.fromUserDto(dto)).thenReturn(mappedUser);
        when(passwordEncoder.encode("12345")).thenReturn("encodedPassword");

        userService.save(dto);

        ArgumentCaptor<UserEntity> captor = ArgumentCaptor.forClass(UserEntity.class);
        verify(userRepo).save(captor.capture());

        UserEntity savedUser = captor.getValue();
        assertEquals("encodedPassword", savedUser.getPasswordHash());
        assertNotEquals("12345", savedUser.getPasswordHash());
    }

    @Test
    public void shouldThrowExceptionWhenEmailAlreadyExists() {
        UserCreateDto dto = new UserCreateDto();
        dto.setEmail("test@test.com");
        dto.setPassword("12345");

        when(userRepo.existsByEmail("test@test.com")).thenReturn(true);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> userService.save(dto)
        );

        assertEquals("User with email test@test.com already exists", exception.getMessage());
        verify(userRepo, never()).save(any(UserEntity.class));
    }

    @Test
    public void shouldReturnUserDetailsWhenUserExists() {
        UserEntity user = new UserEntity();
        user.setEmail("test@test.com");
        user.setPasswordHash("encodedPassword");

        when(userRepo.findByEmail("test@test.com")).thenReturn(Optional.of(user));

        UserDetails userDetails = userService.loadUserByUsername("test@test.com");

        assertNotNull(userDetails);
        assertEquals("test@test.com", userDetails.getUsername());
        assertEquals("encodedPassword", userDetails.getPassword());
    }

    @Test
    public void shouldThrowExceptionWhenUserDoesNotExist() {
        when(userRepo.findByEmail("missing@test.com")).thenReturn(Optional.empty());

        assertThrows(
                UsernameNotFoundException.class,
                () -> userService.loadUserByUsername("missing@test.com")
        );
    }
}
