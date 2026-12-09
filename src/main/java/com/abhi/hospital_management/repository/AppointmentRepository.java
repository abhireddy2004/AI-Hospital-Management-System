package com.abhi.hospital_management.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.hospital_management.entity.Appointment;
import com.abhi.hospital_management.enums.AppointmentStatus;

public interface AppointmentRepository extends JpaRepository<Appointment , Long>{
	 List<Appointment> findByPatientId(Long patientId);
	List<Appointment> findByDoctorId(Long doctorId);
	
	boolean existsByDoctorIdAndAppointmentDateTimeAndStatus(
			Long doctorId,
			LocalDateTime appointmentDataTime,
			AppointmentStatus status
			);
}
