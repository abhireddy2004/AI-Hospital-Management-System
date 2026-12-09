package com.abhi.hospital_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.hospital_management.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor , Long>{

}
