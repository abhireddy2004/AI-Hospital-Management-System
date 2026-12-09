package com.abhi.hospital_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.hospital_management.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient , Long> {

}
