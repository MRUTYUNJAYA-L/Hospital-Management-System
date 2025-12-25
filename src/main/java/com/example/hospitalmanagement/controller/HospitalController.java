package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.dto.DoctorResponseDto;
import com.example.hospitalmanagement.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class HospitalController {

    private final DoctorService doctorService;

    @GetMapping("/doctors")
    public ResponseEntity <List<DoctorResponseDto>> getAllDocters(){
        return ResponseEntity.ok(doctorService.getAllDoctor());
    }
}
