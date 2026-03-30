package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.io.ProfileRequest;
import com.example.demo.io.ProfileResponse;
import com.example.demo.Service.ProfileService;

@RestController
@RequestMapping("/api/auth")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @PostMapping("/register")
    public ProfileResponse register(@RequestBody ProfileRequest request) {
        return profileService.createProfile(request);
    }
}