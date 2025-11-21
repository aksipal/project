package com.example.platform.identity.application;

import com.example.platform.identity.domain.ConflictException;
import com.example.platform.identity.domain.User;
import com.example.platform.identity.domain.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegisterUserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private RegisterUserService registerUserService;

    @BeforeEach
    void setUp() {
        registerUserService = new RegisterUserService(userRepository, passwordEncoder);
    }

    @Test
    void shouldRegisterNewUser() {
        // Given
        RegisterUserRequest request = new RegisterUserRequest(
                "test@example.com",
                "Password123!",
                "Test User"
        );

        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(passwordEncoder.encode("Password123!")).thenReturn("hashed-password");
        
        User savedUser = new User();
        savedUser.setId(java.util.UUID.randomUUID());
        savedUser.setEmail("test@example.com");
        savedUser.setPasswordHash("hashed-password");
        savedUser.setFullName("Test User");
        savedUser.setEmailVerified(false);
        
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User user = invocation.getArgument(0);
            if (user.getId() == null) {
                user.setId(java.util.UUID.randomUUID());
            }
            return user;
        });

        // When
        UserResponse response = registerUserService.register(request);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.email()).isEqualTo("test@example.com");
        assertThat(response.fullName()).isEqualTo("Test User");
        assertThat(response.emailVerified()).isFalse();
        
        verify(userRepository).existsByEmail("test@example.com");
        verify(passwordEncoder).encode("Password123!");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void shouldThrowConflictExceptionWhenEmailAlreadyExists() {
        // Given
        RegisterUserRequest request = new RegisterUserRequest(
                "existing@example.com",
                "Password123!",
                "Test User"
        );

        when(userRepository.existsByEmail("existing@example.com")).thenReturn(true);

        // When/Then
        assertThatThrownBy(() -> registerUserService.register(request))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("Email already registered");

        verify(userRepository).existsByEmail("existing@example.com");
        verify(userRepository, never()).save(any(User.class));
        verify(passwordEncoder, never()).encode(anyString());
    }
}

