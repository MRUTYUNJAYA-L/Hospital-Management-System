package com.example.hospitalmanagement.dto;

import com.example.hospitalmanagement.repository.DoctorRepository;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AppointmentResponseDto {
    private Long id;
    private LocalDateTime localDateTime;
    private String reason;
    private DoctorResponseDto doctorResponseDto;
}
