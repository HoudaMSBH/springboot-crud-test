package com.example.test.controller;

import com.example.test.dto.LoginRequest;
import com.example.test.dto.RegisterRequest;
import com.example.test.dto.UserResponse;
import com.example.test.entity.User;
import com.example.test.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // REGISTER -> retourne UserResponse (sans mot de passe)
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody @Valid RegisterRequest request) {
        User user = userService.register(
                request.getUsername(),
                request.getPassword(),
                request.getRole(),
                request.getAge() != null ? request.getAge() : 18
        );
        return ResponseEntity.ok(UserResponse.fromEntity(user));
    }

    // LOGIN -> retourne UserResponse si OK, sinon 401
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequest request) {
        User user = userService.authenticate(request.getUsername(), request.getPassword());
        if (user == null) {
            return ResponseEntity.status(401).body("Invalid credentials ❌");
        }
        return ResponseEntity.ok(UserResponse.fromEntity(user));
    }
}
