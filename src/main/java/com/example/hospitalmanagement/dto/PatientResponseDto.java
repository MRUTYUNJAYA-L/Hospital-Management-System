package com.example.hospitalmanagement.dto;

import com.example.hospitalmanagement.entity.type.BloodgroupType;
import lombok.Data;

@Data
public class PatientResponseDto {
    private Long id;
    private String name;
    private String gender;
    private String birthdate;
    private BloodgroupType bloodgroupType;
}
