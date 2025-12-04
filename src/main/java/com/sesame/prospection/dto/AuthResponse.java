package com.sesame.prospection.dto;

import jakarta.persistence.Entity;
import lombok.*;


@NoArgsConstructor
@Data
public class AuthResponse {
    private String accessToken;
    private String refreshToken;

    public AuthResponse(String accessToken, String refreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }





}
