package com.example.demo.model.dto.request;

import lombok.Data;

@Data
public class UserUpdateRequest {
    private String fullName;
    private String bio;
    private String avatarUrl;
}
