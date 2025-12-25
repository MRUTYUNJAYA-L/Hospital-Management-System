package com.example.hospitalmanagement.service;

import com.example.hospitalmanagement.entity.Insurance;
import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.repository.InsuranceRepository;
import com.example.hospitalmanagement.repository.Patientrepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

public class Insuranceservice {

    private InsuranceRepository insuranceRepository;
    private Patientrepo patientrepo;
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientrepo.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not found with id:" + patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient);
       return patient;
    }

    @Transactional
    public Patient disaccociateInsuranceFromPatient(Long patientId){
        Patient patient = patientrepo.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not found with id:" + patientId));
        patient.setInsurance(null);

        return patient;
    }
}
