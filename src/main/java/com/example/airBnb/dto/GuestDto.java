package com.example.airBnb.dto;

import com.example.airBnb.entity.User;
import com.example.airBnb.entity.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data

public class GuestDto {
    private Long id;
    private User user;
    private String name;
    private Gender gender;
    private LocalDate dateOfBirth;
}
