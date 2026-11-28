
package com.waste.auth.controller;

import com.waste.auth.entity.User;
import com.waste.auth.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    public record AuthRequest(String username, String password) {
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody AuthRequest request) {

        if (request.username() == null
                || request.password() == null) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Username and password are required")
            );
        }

        User user = authService.register(
                request.username(),
                request.password()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of(
                        "message", "Registration successful",
                        "id", user.getId(),
                        "username", user.getUsername(),
                        "role", user.getRole()
                )
        );
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody AuthRequest request) {

        if (request.username() == null
                || request.password() == null) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Username and password are required")
            );
        }

        String token = authService.login(
                request.username(),
                request.password()
        );

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful",
                        "token", token,
                        "tokenType", "Bearer"
                )
        );
    }
}
