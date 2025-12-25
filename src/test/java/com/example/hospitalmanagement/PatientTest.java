package com.example.hospitalmanagement;

import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.repository.Patientrepo;
import com.example.hospitalmanagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientService patientService;

    @Autowired
    private Patientrepo patientrepo;

    @Test
    public void testPatientrepo(){
        List<Patient> patientList=patientrepo.findAllPatientWithAppointment();  //Hibernate create query automatically
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethod(){
        //Patient patient = patientService.getPatientById(1L);

        //Patient patient=patientrepo.findByName("Suresh Das");
//        List<Patient> patientList = patientrepo.findByBloodGroup(BloodgroupType.A_POSITIVE);
//
//        for (Patient patient:patientList){
//            System.out.println(patient);
//        }
//
//        List<Object[]> bloodGroupList = patientrepo.countEachBloodGroupType();
//        for(Object[] objects: bloodGroupList){
//            System.out.println(objects[0]+" "+ objects[1]);
//        }
        //update query id name
        int rowsUpdated = patientrepo.updateNameWithId("Rahul Senapati",1l);
       System.out.println(rowsUpdated);
//        List<BloodGroupCountResponse> bloodGroupList = patientrepo.countEachBloodGroupType();
//        for(BloodGroupCountResponse bloodGroupCountResponse: bloodGroupList){
//            System.out.println(bloodGroupCountResponse);
//        }
    }
}