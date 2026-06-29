package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.domain.entity.Role;
import com.enterprise.studentmanagement.domain.entity.User;
import com.enterprise.studentmanagement.dto.auth.AuthResponse;
import com.enterprise.studentmanagement.dto.auth.LoginRequest;
import com.enterprise.studentmanagement.dto.auth.RegisterRequest;
import com.enterprise.studentmanagement.exception.BadRequestException;
import com.enterprise.studentmanagement.repository.RoleRepository;
import com.enterprise.studentmanagement.security.jwt.JwtService;
import com.enterprise.studentmanagement.service.AuthService;
import com.enterprise.studentmanagement.service.UserService;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    @SuppressWarnings("null")
    public AuthResponse register(RegisterRequest request) {
        if (userService.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }
        Role role = roleRepository.findByName(request.role())
            .orElseGet(() -> roleRepository.save(Role.builder()
                .name(request.role())
                .description(request.role().name())
                .build()));
        User user = User.builder()
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .firstName(request.firstName())
                .lastName(request.lastName())
                .phone(request.phone())
                .enabled(true)
                .roles(Set.of(role))
                .lastLoginAt(LocalDateTime.now())
                .build();
        User saved = userService.save(user);
            Set<String> roles = Set.of(role.getName().name());
            String token = jwtService.generateToken(saved.getEmail(), roles);
            return new AuthResponse(token, token, saved.getId(), saved.getFirstName() + " " + saved.getLastName(), saved.getEmail(), roles, 7200);
    }

    @Override
    @SuppressWarnings("null")
    public AuthResponse login(LoginRequest request) {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        User user = userService.findByEmail(request.email())
                .orElseThrow(() -> new BadRequestException("Invalid login credentials"));
        user.setLastLoginAt(LocalDateTime.now());
        userService.save(user);
        Set<String> roles = user.getRoles().stream()
            .map(role -> role.getName().name())
            .collect(java.util.stream.Collectors.toSet());
        String token = jwtService.generateToken(user.getEmail(), roles);
        return new AuthResponse(token, token, user.getId(), user.getFirstName() + " " + user.getLastName(), user.getEmail(), roles, 7200);
    }
}
