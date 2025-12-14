package com.example.sweetshop.auth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    private UserRepository userRepository;
    private AuthService authService;

    @BeforeEach
    void setUp() {
        userRepository = Mockito.mock(UserRepository.class);
        authService = new AuthService(userRepository);
    }

    @Test
    void shouldRegisterUserSuccessfully() {
        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.empty());

        User user = authService.register("test@example.com", "password");

        assertNotNull(user);
        assertEquals("test@example.com", user.getEmail());
        assertNotEquals("password", user.getPassword()); // hashed
        verify(userRepository).save(any(User.class));
    }

    @Test
    void shouldFailWhenEmailAlreadyExists() {
        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(new User()));

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> authService.register("test@example.com", "password")
        );

        assertEquals("Email already exists", ex.getMessage());
        verify(userRepository, never()).save(any());
    }
}