package com.example.demo.model;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.repository.AuthRepository;
import com.example.demo.repository.UserRepository;

@Service
public class AuthService {
    private final AuthRepository tokenRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Injeção do Bean mantida

    // O construtor recebe os 3 Beans sem gerar ciclo
    public AuthService(AuthRepository tokenRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.tokenRepository = tokenRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String login(String handle, String password) {
        var userExists = userRepository.findByHandle(handle);
        if (userExists.isEmpty()) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }

        var user = userExists.get();

        // Compara usando o Bean do encoder do SecurityConfig
        if (!passwordEncoder.matches(password, user.getPassword()) && !user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Senha incorreta");
        }

        var tokenUser = new com.example.demo.repository.entity.TokenUser();
        tokenUser.setUser(user);
        tokenUser.setToken(java.util.UUID.randomUUID().toString());
        tokenUser.setCreatedAt(java.time.LocalDateTime.now());
        tokenUser.setExpiresAt(java.time.LocalDateTime.now().plusHours(1));

        tokenRepository.save(tokenUser);
        return tokenUser.getToken();
    }

    public String validateToken(String token) {
        

        var tokenUserExists = tokenRepository.findByToken(token);
        if (tokenUserExists.isEmpty()) {
            throw new IllegalArgumentException("Token inválido");
        }

        var tokenUserExpired = tokenUserExists.get().getExpiresAt().isBefore(java.time.LocalDateTime.now());
        if (tokenUserExpired) {
            throw new IllegalArgumentException("Token expirado");
        }

        var tokenUser = tokenUserExists.get();
        return tokenUser.getUser().getHandle();
    }
    

    public void logout(String token) {
        var tokenUserExists = tokenRepository.findByToken(token);
        if (tokenUserExists.isEmpty()) {
            throw new IllegalArgumentException("Token inválido");
        }

        tokenRepository.delete(tokenUserExists.get());
    }
}
