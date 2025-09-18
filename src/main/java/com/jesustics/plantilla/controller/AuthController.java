package com.jesustics.plantilla.controller;

import com.jesustics.plantilla.config.security.JwtUtils;
import com.jesustics.plantilla.dto.request.LoginRequest;
import com.jesustics.plantilla.dto.request.RegisterRequest;
import com.jesustics.plantilla.dto.response.AuthResponse;
import com.jesustics.plantilla.model.User;
import com.jesustics.plantilla.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        User user = userService.register(request.getUsername(), request.getPassword(), request.getNombre());
        String token = jwtUtils.generateToken(user.getUsername());
        String refreshToken = jwtUtils.generateRefreshToken(user.getUsername());
        return ResponseEntity.ok(new AuthResponse(token, refreshToken,  user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        User user = userService.authenticate(request.getUsername(), request.getPassword());
        String token = jwtUtils.generateToken(user.getUsername());
        String refreshToken = jwtUtils.generateRefreshToken(user.getUsername());
        return ResponseEntity.ok(new AuthResponse(token, refreshToken, user));
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestHeader("Authorization") String bearerToken) {
        if (bearerToken == null || !bearerToken.startsWith("Bearer ")) {
            return ResponseEntity.status(400).body("Token faltante o mal formado");
        }

        String refreshToken = bearerToken.substring(7); // quitar "Bearer "

        if (!jwtUtils.isTokenValid(refreshToken)) {
            return ResponseEntity.status(401).body("Refresh token inválido o expirado");
        }

        String username = jwtUtils.extractUsername(refreshToken);
        String newAccessToken = jwtUtils.generateToken(username);

        return ResponseEntity.ok(new AuthResponse(newAccessToken, null, userService.findByUsername(username)));
    }
}
