package com.abhi.hospital_management.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AppointmentRequest {
	@NotNull(message = "Patient ID is required")
    private Long patientId;
	
	@NotNull(message = "Doctor ID is required")
   private Long doctorId;
	
	
	 @NotNull(message = "Appointment date and time is required")
	 @Future(message = "Appointment date and time must be in the future")
	 private LocalDateTime appointmentDateTime;
     
	 @NotBlank(message = "Reason is required")
	 @Size(max = 255, message = "Reason cannot exceed 255 characters")
	 private String reason;
	 
	 public AppointmentRequest() {
	    }

	 public LocalDateTime getAppointmentDateTime() {
		 return appointmentDateTime;
	 }

	 public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
		 this.appointmentDateTime = appointmentDateTime;
	 }
	 public void setPatientId(Long patientId) {
		    this.patientId = patientId;
		}

		public void setDoctorId(Long doctorId) {
		    this.doctorId = doctorId;
		}

	 public String getReason() {
		 return reason;
	 }

	 public void setReason(String reason) {
		 this.reason = reason;
	 }

	 public Long getPatientId() {
		 return patientId;
	 }

	 public Long getDoctorId() {
		 return doctorId;
	 }
	 
	 
}
