package com.abhi.hospital_management.dto;

import java.time.LocalDateTime;

import com.abhi.hospital_management.enums.AppointmentStatus;


public class AppointmentResponse {
	    private Long id;

	    private Long patientId;
	    private String patientName;

	    private Long doctorId;
	    private String doctorName;

	    private LocalDateTime appointmentDateTime;

	    private AppointmentStatus status;

	    private String reason;

	    public AppointmentResponse() {
	    }

		public Long getPatientId() {
			return patientId;
		}

		public void setPatientId(Long patientId) {
			this.patientId = patientId;
		}

		public String getPatientName() {
			return patientName;
		}

		public void setPatientName(String patientName) {
			this.patientName = patientName;
		}

		public Long getDoctorId() {
			return doctorId;
		}

		public void setDoctorId(Long doctorId) {
			this.doctorId = doctorId;
		}

		public String getDoctorName() {
			return doctorName;
		}

		public void setDoctorName(String doctorName) {
			this.doctorName = doctorName;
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

		public Long getId() {
			return id;
		}
		
		public void setId(Long id) {
		    this.id = id;
		}

	 
}
