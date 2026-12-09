package com.abhi.hospital_management.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.abhi.hospital_management.dto.AppointmentRequest;
import com.abhi.hospital_management.dto.AppointmentResponse;
import com.abhi.hospital_management.entity.Appointment;
import com.abhi.hospital_management.entity.Doctor;
import com.abhi.hospital_management.entity.Patient;
import com.abhi.hospital_management.enums.AppointmentStatus;
import com.abhi.hospital_management.exception.ConflictException;
import com.abhi.hospital_management.exception.ResourceNotFoundException;
import com.abhi.hospital_management.repository.AppointmentRepository;
import com.abhi.hospital_management.repository.DoctorRepository;
import com.abhi.hospital_management.repository.PatientRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentService {
	private final DoctorRepository doctorRepository;
	private final PatientRepository patientRepository;
	private final AppointmentRepository appointmentRepository;
    
    public AppointmentService(DoctorRepository doctorRepository,
    		    PatientRepository patientRepository,
    		    AppointmentRepository appointmentRepository) {
    	
   	  this.doctorRepository = doctorRepository;
   	  this.patientRepository = patientRepository;
   	  this.appointmentRepository = appointmentRepository;
    }
    
    
    @Transactional
    public AppointmentResponse book(AppointmentRequest dto) {
		
    	Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Patient not found with id: " + dto.getPatientId()
                    )
                );
    	
    	Doctor doctor = doctorRepository.findById(dto.getDoctorId())
    			.orElseThrow(() ->
                new ResourceNotFoundException(
                        "Doctor not found with id: " + dto.getDoctorId()
                    )
                );
    	
    	boolean exists = appointmentRepository
    			.existsByDoctorIdAndAppointmentDateTimeAndStatus(
    				  dto.getDoctorId(),
    				  dto.getAppointmentDateTime(),
    				  AppointmentStatus.BOOKED
    			);
    	
    	if(exists) {
    		throw new ConflictException(
    				 "Doctor is not available at the time"
    				);
    	}
    	
    	Appointment appointment = new Appointment();
    	
    	appointment.setPatient(patient);
    	appointment.setDoctor(doctor);
    	appointment.setAppointmentDateTime(dto.getAppointmentDateTime());
    	appointment.setReason(dto.getReason());
    	appointment.setStatus(AppointmentStatus.BOOKED);
    	
    	Appointment savedAppointment = appointmentRepository.save(appointment);
    	
    	return toResponse(savedAppointment);
    	
	}
    
    @Transactional
    public AppointmentResponse cancel(Long id) {
    	Appointment appointment = appointmentRepository.findById(id)
    		    .orElseThrow(() ->
    		        new ResourceNotFoundException(
    		            "Appointment not found with id: " + id
    		        )
    		    );
                
         if(appointment.getStatus() == AppointmentStatus.CANCELLED || 
        		 appointment.getStatus() == AppointmentStatus.COMPLETED) {
        	 throw new ConflictException(
        	            "Cannot cancel an appointment that is already " +
        	            appointment.getStatus()
        	        );
         }
         
         appointment.setStatus(AppointmentStatus.CANCELLED);
         
         Appointment updatedAppointment = appointmentRepository.save(appointment);
         
         
         return toResponse(updatedAppointment);
         
    }
    
    @Transactional(readOnly = true)
    public AppointmentResponse getById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Appointment not found with id: " + id
                )
            );

        return toResponse(appointment);
    }
    
    
    @Transactional(readOnly = true)
    public Page<AppointmentResponse> getAll(Pageable pageable) {

        return appointmentRepository.findAll(pageable)
                .map(this::toResponse);
    }
    
    @Transactional(readOnly = true)
    public List<AppointmentResponse> getByPatient(Long patientId){
    	
    	if(!patientRepository.existsById(patientId)) {
    		throw new ResourceNotFoundException(
    	            "Patient not found with id: " + patientId
    	        );
    	}
    	return appointmentRepository.findByPatientId(patientId)
                .stream()
                .map(this::toResponse)
                .toList();
    }
    
    @Transactional(readOnly = true)
    public List<AppointmentResponse> getByDoctor(Long doctorId) {

        if (!doctorRepository.existsById(doctorId)) {
            throw new ResourceNotFoundException(
                "Doctor not found with id: " + doctorId
            );
        }

        return appointmentRepository.findByDoctorId(doctorId)
                .stream()
                .map(this::toResponse)
                .toList();
    }
    
    
    private AppointmentResponse toResponse(Appointment appointment) {
    	AppointmentResponse response = new AppointmentResponse();
    	
    	 response.setId(appointment.getId());
    	 response.setPatientId(appointment.getPatient().getId());
    	 response.setPatientName(appointment.getPatient().getName());
    	 
    	 response.setDoctorId(appointment.getDoctor().getId());
    	 response.setDoctorName(appointment.getDoctor().getName());
    	 
    	 response.setAppointmentDateTime(
    		        appointment.getAppointmentDateTime()
    		    );

    		    response.setStatus(appointment.getStatus());
    		    response.setReason(appointment.getReason());

    		    return response;
    	 
    }
}
