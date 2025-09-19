package com.example.test.dto;

import com.example.test.entity.User;

public class UserResponse {

    private Long id;
    private String username;
    private String role;

    // Constructeur vide
    public UserResponse() {}

    // Constructeur complet
    public UserResponse(Long id, String username, String role) {
        this.id = id;
        this.username = username;
        this.role = role;
    }

    // Méthode utilitaire pour mapper un User vers UserResponse
    public static UserResponse fromEntity(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole().getName() // récupère le nom du rôle
        );
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}

