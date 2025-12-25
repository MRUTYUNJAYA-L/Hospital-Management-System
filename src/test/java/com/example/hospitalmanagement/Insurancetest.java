package com.example.hospitalmanagement;

import com.example.hospitalmanagement.entity.Insurance;
import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.service.Insuranceservice;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class Insurancetest {

    @Autowired
    private Insuranceservice insuranceservice;

    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder()
                .policynumber("CANARA_3432")
                .provider("CANARA")
                .validUnit(LocalDate.of(2030,12,12))
                .build();

        Patient patient = insuranceservice.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);

    }
}
