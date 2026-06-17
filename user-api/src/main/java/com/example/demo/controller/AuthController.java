package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.AuthService;
import com.example.demo.model.dto.LoginRequestDTO;
import com.example.demo.model.dto.TokenResponseDTO;
import com.example.demo.repository.AuthRepository;

import jakarta.annotation.Resource;


@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        String tokenGerado = authService.login(loginRequest.handle(), loginRequest.password());
        return ResponseEntity.ok(new TokenResponseDTO(tokenGerado));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader("Authorization") String authorizationHeader) {
        String tokenPuro = authorizationHeader.replace("Bearer ", "");
        
        authService.logout(tokenPuro);
        return ResponseEntity.noContent().build();
    }
}
