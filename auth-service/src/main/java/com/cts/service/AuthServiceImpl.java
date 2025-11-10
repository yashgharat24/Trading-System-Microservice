package com.cts.service;

import com.cts.dtos.LoginDto;
import com.cts.dtos.RegisterDto;
import com.cts.entity.Role;
import com.cts.entity.User;
import com.cts.repository.RoleRepository;
import com.cts.repository.UserRepository;
import com.cts.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;



    @Override
    public String login(LoginDto loginDto) {
        System.out.println("Login attempt: " + loginDto.usernameOrEmail());

        User user = userRepository.findByUsernameOrEmail(loginDto.usernameOrEmail(), loginDto.usernameOrEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Validate password
        if (!passwordEncoder.matches(loginDto.password(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Convert roles to GrantedAuthority
        List<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());

        // Generate token with roles
        return jwtTokenProvider.generateToken(user.getUsername(), authorities);
    }


    @Override
    public String register(RegisterDto registerDto) {
        if(userRepository.existsByUsername(registerDto.getUsername())){
            throw new RuntimeException("Username already exists");
        }
        if(userRepository.existsByEmail(registerDto.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(registerDto.getName());
        user.setUsername(registerDto.getUsername());
        user.setEmail(registerDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        Role role = roleRepository.findByName("ROLE_USER").get();
        user.setRoles(List.of(role));
        userRepository.save(user);

        return "User registered successfully";
    }


    @Override
    public List<String> getUserRoles(String username) {
        User user = userRepository.findByUsernameOrEmail(username, username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toList());
    }

    @Override
    public String validateTokenAndGetUsername(String token) {
        if (!jwtTokenProvider.validateToken(token)) {
            throw new RuntimeException("Invalid token");
        }
        return jwtTokenProvider.getUsernameFromToken(token);
    }

    @Override
    public List<String> getRolesFromToken(String token) {
        if (!jwtTokenProvider.validateToken(token)) {
            throw new RuntimeException("Invalid token");
        }
        return jwtTokenProvider.getRolesFromToken(token);
    }
}
