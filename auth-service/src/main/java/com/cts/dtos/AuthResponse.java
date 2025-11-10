package com.cts.dtos;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class AuthResponse {

    private String accessToken;
    private String type="Bearer";
    private String username;
    private List<String> roles;
}
