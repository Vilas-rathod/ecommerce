package com.ecomm.identity.service;

import com.ecomm.identity.dto.AuthRequest;
import com.ecomm.identity.dto.AuthResponse;
import com.ecomm.identity.dto.ForgotPasswordRequest;
import com.ecomm.identity.dto.RegisterRequest;
import com.ecomm.identity.dto.RefreshTokenRequest;
import com.ecomm.identity.dto.ResetPasswordRequest;
import com.ecomm.identity.dto.VerifyOtpRequest;
import com.ecomm.identity.entity.Role;
import com.ecomm.identity.entity.User;
import com.ecomm.identity.repository.RoleRepository;
import com.ecomm.identity.repository.UserRepository;
import com.ecomm.identity.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final EmailService emailService;
    private final OtpService otpService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already registered");
        }

        Role customerRole = roleRepository.findByName("CUSTOMER")
                .orElseGet(() -> roleRepository.save(Role.builder().name("CUSTOMER").build()));

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .enabled(false)
                .roles(Set.of(customerRole))
                .build();
        userRepository.save(user);
        var verificationToken = tokenService.createVerificationToken(user);
        emailService.sendVerificationEmail(user, verificationToken.getToken());
        return new AuthResponse("", "", "Bearer");
    }

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        var refreshToken = tokenService.createRefreshToken(user);
        String accessToken = jwtProvider.generateToken(user.getEmail(), user.getRoles().stream().map(Role::getName).collect(java.util.stream.Collectors.toSet()));
        return new AuthResponse(accessToken, refreshToken.getToken(), "Bearer");
    }

    public AuthResponse refreshToken(RefreshTokenRequest request) {
        var refreshToken = tokenService.verifyRefreshToken(request.getRefreshToken());
        var user = refreshToken.getUser();
        String accessToken = jwtProvider.generateToken(user.getEmail(), user.getRoles().stream().map(Role::getName).collect(java.util.stream.Collectors.toSet()));
        return new AuthResponse(accessToken, refreshToken.getToken(), "Bearer");
    }

    public void requestPasswordReset(ForgotPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Email not found"));
        var resetToken = tokenService.createPasswordResetToken(user);
        emailService.sendPasswordResetEmail(user, resetToken.getToken());
    }

    @Transactional
    public void resetPassword(ResetPasswordRequest request) {
        var resetToken = tokenService.verifyPasswordResetToken(request.getToken());
        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
    }

    @Transactional
    public void verifyEmail(String token) {
        var verificationToken = tokenService.verifyEmailToken(token);
        User user = verificationToken.getUser();
        user.setEnabled(true);
        userRepository.save(user);
    }

    public void sendOtp(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        var otpCode = otpService.generateOtp(user);
        emailService.sendOtp(user, otpCode.getCode());
    }

    public boolean verifyOtp(VerifyOtpRequest request) {
        return otpService.validateOtp(request.getUserId(), request.getCode());
    }
}
