package com.example.airBnb.service;

import com.example.airBnb.dto.ProfileUpdateRequestDto;
import com.example.airBnb.dto.UserDto;
import com.example.airBnb.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}
