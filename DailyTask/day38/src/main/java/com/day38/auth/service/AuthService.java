package com.day38.auth.service;

import com.day38.auth.dto.TokenResponse;
import com.day38.auth.entity.RefreshToken;
import com.day38.auth.entity.UserAccount;
import com.day38.auth.repository.RefreshTokenRepository;
import com.day38.auth.repository.UserRepository;
import com.day38.auth.security.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshRepository;
    private final JwtService jwtService;
    private final long refreshExpiration;
    private final SecureRandom random = new SecureRandom();

    public AuthService(
            AuthenticationManager authenticationManager,
            UserRepository userRepository,
            RefreshTokenRepository refreshRepository,
            JwtService jwtService,
            @Value("${jwt.refresh-expiration-ms}") long refreshExpiration) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.refreshRepository = refreshRepository;
        this.jwtService = jwtService;
        this.refreshExpiration = refreshExpiration;
    }

    public TokenResponse login(String username, String password) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password));

        UserAccount user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));

        return createTokenPair(user);
    }

    @Transactional
    public TokenResponse refresh(String rawToken) {
        String hash = hashToken(rawToken);

        RefreshToken oldToken = refreshRepository.findByTokenHash(hash)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Invalid refresh token"));

        if (oldToken.isRevoked() || oldToken.getExpiresAt().isBefore(Instant.now())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Expired or revoked refresh token");
        }

        oldToken.setRevoked(true);
        refreshRepository.save(oldToken);

        UserAccount user = userRepository.findByUsername(oldToken.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));

        return createTokenPair(user);
    }

    @Transactional
    public void logout(String rawToken) {
        refreshRepository.findByTokenHash(hashToken(rawToken))
                .ifPresent(token -> {
                    token.setRevoked(true);
                    refreshRepository.save(token);
                });
    }

    private TokenResponse createTokenPair(UserAccount user) {
        String accessToken = jwtService.generateToken(
                user.getUsername(), user.getRole().name());

        byte[] bytes = new byte[48];
        random.nextBytes(bytes);
        String refreshToken = Base64.getUrlEncoder()
                .withoutPadding().encodeToString(bytes);

        RefreshToken stored = new RefreshToken();
        stored.setUsername(user.getUsername());
        stored.setTokenHash(hashToken(refreshToken));
        stored.setExpiresAt(Instant.now().plusMillis(refreshExpiration));
        stored.setRevoked(false);
        refreshRepository.save(stored);

        return new TokenResponse(accessToken, refreshToken, "Bearer", 300);
    }

    private String hashToken(String token) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(token.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (Exception ex) {
            throw new IllegalStateException("Unable to hash refresh token", ex);
        }
    }
}
