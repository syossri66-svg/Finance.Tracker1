package FinanceTracker.com.demo.controllers;

import FinanceTracker.com.demo.dto.JwtResponseDto;
import FinanceTracker.com.demo.dto.LoginDto;
import FinanceTracker.com.demo.dto.RegisterDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final FinanceTracker.com.demo.controllers.AuthService authService;

    @Autowired
    public AuthController(FinanceTracker.com.demo.controllers.AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterDto registerDto) {
        authService.register(registerDto);
        return new ResponseEntity<>("User registered successfully!", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponseDto> login(@Valid @RequestBody LoginDto loginDto) {
        String token = authService.login(loginDto);

        return ResponseEntity.ok(JwtResponseDto.builder()
                .accessToken(token)
                .username(loginDto.getUsername())
                .build());
    }
}