package com.example.demo.Service;

import com.example.demo.io.ProfileRequest;
import com.example.demo.io.ProfileResponse;

public interface ProfileService 
{
    ProfileResponse createProfile(ProfileRequest request);
}