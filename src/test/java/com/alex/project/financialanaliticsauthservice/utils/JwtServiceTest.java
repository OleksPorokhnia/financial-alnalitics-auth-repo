package com.alex.project.financialanaliticsauthservice.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JwtServiceTest {

    @InjectMocks
    JwtService jwtService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(jwtService, "secretKey", "ererttr3456gfsdfgre5464356trefretwert435456345tret543456=");
    }

    @Test
    void generateTokenWithCorrectData(){
        CustomUserDetails customUserDetails = mock(CustomUserDetails.class);
        CustomUserDetails otherUserDetails = mock(CustomUserDetails.class);

        when(jwtService.generateToken(customUserDetails)).thenReturn("some-token");

        String token = jwtService.generateToken(customUserDetails);

        assertNotNull(token);
        assertNotNull(jwtService.extractUsername(token));
        assertFalse(jwtService.isTokenExpired(token));
        assertTrue(jwtService.isTokenValid(token, customUserDetails));
        assertFalse(jwtService.isTokenValid(token, otherUserDetails));
    }
}
