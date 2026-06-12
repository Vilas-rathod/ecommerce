package com.ecomm.identity.service;

import com.ecomm.identity.entity.RefreshToken;
import com.ecomm.identity.entity.User;
import com.ecomm.identity.entity.VerificationToken;
import com.ecomm.identity.repository.RefreshTokenRepository;
import com.ecomm.identity.repository.VerificationTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenService {

    @Value("${security.refresh.expiration-ms}")
    private long refreshExpirationMs;

    private final RefreshTokenRepository refreshTokenRepository;
    private final VerificationTokenRepository verificationTokenRepository;

    public RefreshToken createRefreshToken(User user) {
        String token = UUID.randomUUID().toString();
        RefreshToken refreshToken = RefreshToken.builder()
                .token(token)
                .user(user)
                .expiryDate(Instant.now().plusMillis(refreshExpirationMs))
                .revoked(false)
                .build();
        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyRefreshToken(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));
        if (refreshToken.isRevoked() || refreshToken.getExpiryDate().isBefore(Instant.now())) {
            throw new IllegalArgumentException("Refresh token expired or revoked");
        }
        return refreshToken;
    }

    @Transactional
    public void revokeRefreshToken(String token) {
        RefreshToken refreshToken = verifyRefreshToken(token);
        refreshToken.setRevoked(true);
        refreshTokenRepository.save(refreshToken);
    }

    public VerificationToken createVerificationToken(User user) {
        String token = UUID.randomUUID().toString();
        VerificationToken verificationToken = VerificationToken.builder()
                .token(token)
                .user(user)
                .expiryDate(Instant.now().plusSeconds(3600))
                .tokenType("EMAIL_VERIFICATION")
                .used(false)
                .build();
        return verificationTokenRepository.save(verificationToken);
    }

    public VerificationToken createPasswordResetToken(User user) {
        String token = UUID.randomUUID().toString();
        VerificationToken verificationToken = VerificationToken.builder()
                .token(token)
                .user(user)
                .expiryDate(Instant.now().plusSeconds(1800))
                .tokenType("PASSWORD_RESET")
                .used(false)
                .build();
        return verificationTokenRepository.save(verificationToken);
    }

    public VerificationToken verifyEmailToken(String token) {
        VerificationToken verificationToken = verificationTokenRepository.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("Invalid verification token"));
        if (!"EMAIL_VERIFICATION".equals(verificationToken.getTokenType())) {
            throw new IllegalArgumentException("Token is not for email verification");
        }
        if (verificationToken.isUsed() || verificationToken.getExpiryDate().isBefore(Instant.now())) {
            throw new IllegalArgumentException("Verification token expired or already used");
        }
        verificationToken.setUsed(true);
        return verificationTokenRepository.save(verificationToken);
    }

    public VerificationToken verifyPasswordResetToken(String token) {
        VerificationToken verificationToken = verificationTokenRepository.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("Invalid password reset token"));
        if (!"PASSWORD_RESET".equals(verificationToken.getTokenType())) {
            throw new IllegalArgumentException("Token is not for password reset");
        }
        if (verificationToken.isUsed() || verificationToken.getExpiryDate().isBefore(Instant.now())) {
            throw new IllegalArgumentException("Password reset token expired or already used");
        }
        verificationToken.setUsed(true);
        return verificationTokenRepository.save(verificationToken);
    }
}
