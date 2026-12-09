package com.abhi.hospital_management.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.abhi.hospital_management.dto.DoctorRequest;
import com.abhi.hospital_management.dto.DoctorResponse;
import com.abhi.hospital_management.entity.Doctor;
import com.abhi.hospital_management.exception.ResourceNotFoundException;
import com.abhi.hospital_management.repository.DoctorRepository;

@Service
public class DoctorService {
     private final DoctorRepository doctorRepository;
     
     public DoctorService(DoctorRepository doctorRepository) {
    	 this.doctorRepository = doctorRepository;
     }
     
     //CREATE
     public DoctorResponse save(DoctorRequest dto){
    	 Doctor doctor = toEntity(dto);
    	 
    	 Doctor savedDoctor = doctorRepository.save(doctor);
    	 
    	 return toResponse(savedDoctor);
     }
     
     public Page<DoctorResponse> getAll(Pageable pageable) {

    	    return doctorRepository.findAll(pageable)
    	            .map(this::toResponse);
    	}
     

		public DoctorResponse getById(Long id) {
		
		    Doctor doctor = doctorRepository.findById(id)
		            .orElseThrow(() ->
		                new ResourceNotFoundException(
		                    "Doctor not found with id: " + id
		                )
		            );
		
		    return toResponse(doctor);
		}
		
		// DELETE
		public void delete(Long id) {
		
		    if (!doctorRepository.existsById(id)) {
		        throw new ResourceNotFoundException(
		            "Doctor not found with id: " + id
		        );
		    }
		
		    doctorRepository.deleteById(id);
		}
		
		// UPDATE
		public DoctorResponse update(Long id, DoctorRequest doctor) {
		
		    Doctor existingDoctor = doctorRepository.findById(id)
		            .orElseThrow(() ->
		                new ResourceNotFoundException(
		                    "Doctor not found with id: " + id
		                )
		            );
		
		    existingDoctor.setName(doctor.getName());
		    existingDoctor.setSpecialization(doctor.getSpecialization());
		    existingDoctor.setPhoneNumber(doctor.getPhoneNumber());
		    existingDoctor.setEmail(doctor.getEmail());
		
		    Doctor updatedDoctor = doctorRepository.save(existingDoctor);
		
		    return toResponse(updatedDoctor);
		}

     
     private Doctor toEntity(DoctorRequest dto) {
    	 
    	 Doctor doctor = new Doctor();
    	 
    	 doctor.setName(dto.getName());
    	 doctor.setSpecialization(dto.getSpecialization());
    	 doctor.setPhoneNumber(dto.getPhoneNumber());
    	 doctor.setEmail(dto.getEmail());
    	 
    	 return doctor;
     }
     
     
     //ENTIRY TO RESPONSE DTO
     private DoctorResponse toResponse(Doctor doctor) {
    	 DoctorResponse response = new DoctorResponse();
    	 
    	 response.setId(doctor.getId());
    	 response.setName(doctor.getName());
    	 response.setSpecialization(doctor.getSpecialization());
    	 response.setPhoneNumber(doctor.getPhoneNumber());
    	 response.setEmail(doctor.getEmail());
    	 
    	 return response; 
     }
     
}
