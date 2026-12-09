package com.abhi.hospital_management.entity;

import java.time.LocalDateTime;


import com.abhi.hospital_management.enums.AppointmentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "appointment")
public class Appointment {
   
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "patient_id" ,nullable = false)
	private Patient patient;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "doctor_id", nullable = false)
	private Doctor doctor;
	
	@Column(nullable = false)
	private LocalDateTime appointmentDateTime;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private AppointmentStatus status;
	
	 private String reason;
	 
	 public Appointment() {
		 
	 }


	 public Long getId() {
		return id;
	}

	 public Patient getPatient() {
		 return patient;
	 }

	 public void setPatient(Patient patient) {
		 this.patient = patient;
	 }

	 public Doctor getDoctor() {
		 return doctor;
	 }

	 public void setDoctor(Doctor doctor) {
		 this.doctor = doctor;
	 }

	 public LocalDateTime getAppointmentDateTime() {
		    return appointmentDateTime;
		}

		public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
		    this.appointmentDateTime = appointmentDateTime;
		}

	 public AppointmentStatus getStatus() {
		 return status;
	 }

	 public void setStatus(AppointmentStatus status) {
		 this.status = status;
	 }

	 public String getReason() {
		 return reason;
	 }

	 public void setReason(String reason) {
		 this.reason = reason;
	 }
	 
	 
	
	
}
