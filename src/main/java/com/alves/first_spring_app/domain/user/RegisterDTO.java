package com.alves.first_spring_app.domain.user;

public record RegisterDTO(String login, String password, UserRole role) {
}
