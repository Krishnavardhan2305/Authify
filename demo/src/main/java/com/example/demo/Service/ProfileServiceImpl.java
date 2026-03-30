package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserEntity;
import com.example.demo.io.ProfileRequest;
import com.example.demo.io.ProfileResponse;
import com.example.demo.Repository.UserRepo;

import java.time.LocalDateTime;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private EmailService emailService;   // ✅ ADD THIS

    @Override
    public ProfileResponse createProfile(ProfileRequest request) {

        UserEntity user = new UserEntity();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        // ✅ OTP logic
        String otp = String.valueOf((int)(Math.random() * 900000) + 100000);
        user.setVerifyOtp(otp);
        user.setVerifyOtpExpireAt(LocalDateTime.now().plusMinutes(5));
        user.setIsAccountVerified(false);

        // Save to DB
        UserEntity savedUser = userRepo.save(user);

        // ✅ SEND OTP EMAIL HERE
        emailService.sendOtp(savedUser.getEmail(), otp);

        return ProfileResponse.builder()
                .userId(String.valueOf(savedUser.getId()))
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .isAccountVerified(savedUser.getIsAccountVerified())
                .build();
    }
}