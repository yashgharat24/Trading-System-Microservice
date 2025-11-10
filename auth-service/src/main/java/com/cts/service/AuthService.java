package com.cts.service;

import java.util.List;

import com.cts.dtos.LoginDto;
import com.cts.dtos.RegisterDto;

public interface AuthService {

    String login(LoginDto loginDto);

    String register(RegisterDto registerDto);

    List<String> getUserRoles(String username);

    String validateTokenAndGetUsername(String token);

    List<String> getRolesFromToken(String token);
}
