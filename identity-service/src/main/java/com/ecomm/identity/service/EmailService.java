package com.ecomm.identity.service;

import com.ecomm.identity.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {

    public void sendVerificationEmail(User user, String token) {
        log.info("Send email verification to {} with token {}", user.getEmail(), token);
    }

    public void sendPasswordResetEmail(User user, String token) {
        log.info("Send password reset to {} with token {}", user.getEmail(), token);
    }

    public void sendOtp(User user, String otpCode) {
        log.info("Send OTP {} to {}", otpCode, user.getEmail());
    }
}
