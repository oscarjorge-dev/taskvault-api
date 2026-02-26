package com.oscar.taskvault.controller;

import com.oscar.taskvault.dto.AuthLoginRequest;
import com.oscar.taskvault.dto.AuthRegisterRequest;
import com.oscar.taskvault.dto.AuthResponse;
import com.oscar.taskvault.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public String register(@Valid @RequestBody AuthRegisterRequest req) {
        return authService.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthLoginRequest req) {
        return authService.login(req);
    }
}