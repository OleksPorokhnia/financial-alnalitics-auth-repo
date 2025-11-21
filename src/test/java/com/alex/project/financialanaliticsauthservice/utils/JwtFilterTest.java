package com.alex.project.financialanaliticsauthservice.utils;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JwtFilterTest {

    @Mock
    JwtService jwtService;

    @Mock
    CustomUserDetailsService customUserDetailsService;

    @Mock
    HttpServletRequest httpServletRequest;

    @Mock
    HttpServletResponse httpServletResponse;

    @Mock
    FilterChain filterChain;

    JwtFilter jwtFilter;

    @BeforeEach
    void setUp() {
        jwtFilter = new JwtFilter(jwtService, customUserDetailsService);
        SecurityContextHolder.clearContext();
    }

    @ParameterizedTest
    @ValueSource(strings = {"/auth/login", "/auth/registration"})
    void shouldSkipAuthEndpoints(String path) throws Exception {
        when(httpServletRequest.getServletPath()).thenReturn(path);

        jwtFilter.doFilter(httpServletRequest, httpServletResponse, filterChain);

        verify(jwtService, never()).extractUsername(any());
        verify(filterChain).doFilter(httpServletRequest, httpServletResponse);
    }

    @Test
    void requestWithoutToken() throws Exception {
        when(httpServletRequest.getServletPath()).thenReturn("/some/path");
        when(httpServletRequest.getHeader("Authorization")).thenReturn(null);

        jwtFilter.doFilterInternal(httpServletRequest, httpServletResponse, filterChain);

        assertNull(SecurityContextHolder.getContext().getAuthentication());
        verify(filterChain).doFilter(httpServletRequest, httpServletResponse);
    }

    @Test
    void shouldNotAuthenticateWhenTokenInvalid() throws Exception {
        when(httpServletRequest.getServletPath()).thenReturn("/api/test");
        when(httpServletRequest.getHeader("Authorization")).thenReturn("Bearer abc");

        when(jwtService.extractUsername("abc")).thenReturn("test@example.com");

        CustomUserDetails user = mock(CustomUserDetails.class);
        when(customUserDetailsService.loadUserByUsername("test@example.com")).thenReturn(user);
        when(jwtService.isTokenValid("abc", user)).thenReturn(false);

        jwtFilter.doFilterInternal(httpServletRequest, httpServletResponse, filterChain);

        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void shouldAuthenticateWhenTokenValid() throws Exception {
        when(httpServletRequest.getServletPath()).thenReturn("/api/test");
        when(httpServletRequest.getHeader("Authorization")).thenReturn("Bearer abc");

        when(jwtService.extractUsername("abc")).thenReturn("test@example.com");

        CustomUserDetails user = mock(CustomUserDetails.class);
        when(customUserDetailsService.loadUserByUsername("test@example.com")).thenReturn(user);
        when(jwtService.isTokenValid("abc", user)).thenReturn(true);

        jwtFilter.doFilterInternal(httpServletRequest, httpServletResponse, filterChain);

        assertNotNull(SecurityContextHolder.getContext().getAuthentication());    }
}
