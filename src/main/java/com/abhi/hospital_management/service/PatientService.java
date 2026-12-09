package com.abhi.hospital_management.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.abhi.hospital_management.dto.PatientRequest;
import com.abhi.hospital_management.dto.PatientResponse;
import com.abhi.hospital_management.entity.Patient;
import com.abhi.hospital_management.exception.ResourceNotFoundException;
import com.abhi.hospital_management.repository.PatientRepository;

@Service
public class PatientService {
     private final PatientRepository patientRepository;
     
     public PatientService(PatientRepository patientRepository) {
    	 this.patientRepository = patientRepository;
     }
     
     //CREATE
     public PatientResponse save(PatientRequest dto) {
    	 Patient patient = toEntity(dto);

         Patient savedPatient = patientRepository.save(patient);

         return toResponse(savedPatient);
     }
     

	 //GET ALL
     //PAGINATION
     public Page<PatientResponse> getAll(Pageable pageable){
     	return patientRepository.findAll(pageable)
     			.map(this::toResponse);
     }
     
	 // GET BY ID
     public PatientResponse getById(Long id) {
    	 
    	 Patient patient = patientRepository.findById(id)
    	            .orElseThrow(() ->
    	                new ResourceNotFoundException(
    	                    "Patient not found with id: " + id
    	                )
    	            );
    	 
    	 return toResponse(patient);
     }
     
     //DELETE
     public void delete(Long id) {

    	    if (!patientRepository.existsById(id)) {
    	        throw new ResourceNotFoundException(
    	            "Patient not found with id: " + id
    	        );
    	    }

    	    patientRepository.deleteById(id);
    	}
     
  // UPDATE
     public PatientResponse update(Long id, PatientRequest dto) {
    	 Patient existingPatient = patientRepository.findById(id)
    	            .orElseThrow(() ->
    	                new RuntimeException("Patient not found")
    	            );

         existingPatient.setName(dto.getName());
         existingPatient.setAge(dto.getAge());
         existingPatient.setDisease(dto.getDisease());
         existingPatient.setGender(dto.getGender());
         existingPatient.setPhoneNumber(dto.getPhoneNumber());
         existingPatient.setEmail(dto.getEmail());

         Patient updatedPatient = patientRepository.save(existingPatient);

         return toResponse(updatedPatient);
     }
    
    // REQUEST DTO TO ENTITY
    private Patient toEntity(PatientRequest dto) {
    	Patient patient = new Patient();
    	
    	patient.setName(dto.getName());
    	patient.setAge(dto.getAge());
    	patient.setDisease(dto.getDisease());
    	patient.setGender(dto.getGender());
    	patient.setPhoneNumber(dto.getPhoneNumber());
    	patient.setEmail(dto.getEmail());
    	
    	return patient;
    }
    
    //ENTITY TO RESPONSE
    private PatientResponse toResponse(Patient patient) {
    	PatientResponse response = new PatientResponse();
    	
    	response.setId(patient.getId());
    	response.setName(patient.getName());
    	response.setAge(patient.getAge());
    	response.setDisease(patient.getDisease());
    	response.setGender(patient.getGender());
    	response.setPhoneNumber(patient.getPhoneNumber());
    	response.setEmail(patient.getEmail());
    	
    	return response;
    }
    
}
