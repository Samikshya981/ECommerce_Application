package com.clickandcart.ecommercebackend.service;

import com.clickandcart.ecommercebackend.dtos.AuthRequest;
import com.clickandcart.ecommercebackend.dtos.AuthResponse;
import com.clickandcart.ecommercebackend.dtos.RegisterRequest;
import com.clickandcart.ecommercebackend.entity.User;
import com.clickandcart.ecommercebackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final BCryptPasswordEncoder passwordEncoder;

    // ✅ REGISTER — Save user only, do NOT authenticate here
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // First user becomes ROLE_ADMIN else ROLE_USER
       String role = userRepository.count() == 0 ? "ADMIN" : "USER";


        User newUser = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

        userRepository.save(newUser);

        // ✅ No token here — ask user to login after register
        return AuthResponse.builder()
                .id(newUser.getId())
                .username(newUser.getUsername())
                .role(newUser.getRole())
                .message("Registration successful! Please login.")
                .build();
    }


    // ✅ LOGIN authentication
    public AuthResponse login(AuthRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        } catch (BadCredentialsException ex) {
            throw new RuntimeException("Invalid email or password");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return AuthResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole())
                .message("Login successful")
                .build();
    }
}
