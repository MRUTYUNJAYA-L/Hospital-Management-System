package com.example.hospitalmanagement.repository;

import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.entity.type.BloodgroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface Patientrepo extends JpaRepository<Patient, Long> {

    Patient findByName(String name);

    List<Patient> findByNameContainingOrderByIdDesc(String query);

    @Query("SELECT p FROM Patient p WHERE p.bloodgroup = ?1")
    List<Patient> findByBloodGroup(BloodgroupType bloodGroup);

    @Query("select p from Patient p where p.birthdate > :birthdate")
    List<Patient> findByBornAfterDate(@Param("birthdate") LocalDate localDate);

    @Query("select p.bloodgroup, Count(p) from Patient p group by p.bloodgroup")
    List<Object[]> countEachBloodGroupType();

    // make native query pageable
    @Query(value = "select * from patient",
            countQuery = "select count(*) from patient",
            nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);

    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name = :name where p.id = :id")
    int updateNameWithId(@Param("name") String name,
                         @Param("id") Long id);

    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> findAllPatientWithAppointment();
}
