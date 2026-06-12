package com.ecomm.identity.service;

import com.ecomm.identity.entity.OtpCode;
import com.ecomm.identity.entity.User;
import com.ecomm.identity.repository.OtpCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class OtpService {

    @Value("${security.otp.expiration-seconds}")
    private long otpExpirationSeconds;

    private final OtpCodeRepository otpCodeRepository;

    public OtpCode generateOtp(User user) {
        String code = String.format("%06d", new SecureRandom().nextInt(1_000_000));
        OtpCode otpCode = OtpCode.builder()
                .user(user)
                .code(code)
                .expiresAt(Instant.now().plusSeconds(otpExpirationSeconds))
                .verified(false)
                .build();
        return otpCodeRepository.save(otpCode);
    }

    public boolean validateOtp(Long userId, String code) {
        OtpCode otpCode = otpCodeRepository.findByUserIdAndVerifiedFalse(userId)
                .orElseThrow(() -> new IllegalArgumentException("OTP not found or already verified"));
        if (otpCode.getExpiresAt().isBefore(Instant.now())) {
            throw new IllegalArgumentException("OTP has expired");
        }
        if (!otpCode.getCode().equals(code)) {
            throw new IllegalArgumentException("Invalid OTP code");
        }
        otpCode.setVerified(true);
        otpCodeRepository.save(otpCode);
        return true;
    }
}
