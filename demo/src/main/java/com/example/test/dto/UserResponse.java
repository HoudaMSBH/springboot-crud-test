package com.example.test.dto;

import com.example.test.entity.User;
import lombok.Getter;

@Getter
public class UserResponse {
    private Long id;
    private String username;
    private String role;

    public static UserResponse fromEntity(User user) {
        UserResponse resp = new UserResponse();
        resp.id = user.getId();
        resp.username = user.getUsername();
        resp.role = user.getRole().getName();
        return resp;
    }
}
