package com.abhi.hospital_management.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abhi.hospital_management.dto.AppointmentRequest;
import com.abhi.hospital_management.dto.AppointmentResponse;
import com.abhi.hospital_management.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
	private final AppointmentService appointmentService;
	
	public AppointmentController(AppointmentService appointmentService) {
		this.appointmentService = appointmentService;
	}
	
	@PostMapping
	public ResponseEntity<AppointmentResponse> book(@Valid @RequestBody AppointmentRequest dto){
		
		AppointmentResponse response = appointmentService.book(dto);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	 @PatchMapping("/{id}/cancel")
	public ResponseEntity<AppointmentResponse> cancel(@PathVariable Long id) {

        AppointmentResponse response = appointmentService.cancel(id);

        return ResponseEntity.ok(response);
    }
	 
	 // Get appointment by ID
	    @GetMapping("/{id}")
	    public ResponseEntity<AppointmentResponse> getById(@PathVariable Long id) {

	        return ResponseEntity.ok(appointmentService.getById(id));
	    }
	    
	    @GetMapping("/page")
	    public ResponseEntity<Page<AppointmentResponse>> getAllPaginated(

	            @RequestParam(defaultValue = "0") int page,
	            @RequestParam(defaultValue = "5") int size,
	            @RequestParam(defaultValue = "id") String sortBy,
	            @RequestParam(defaultValue = "asc") String direction) {

	        Sort sort = direction.equalsIgnoreCase("desc")
	                ? Sort.by(sortBy).descending()
	                : Sort.by(sortBy).ascending();

	        Pageable pageable = PageRequest.of(page, size, sort);

	        return ResponseEntity.ok(appointmentService.getAll(pageable));
	    }
      
	 // Get appointments by patient ID
	    @GetMapping("/patient/{patientId}")
	    public ResponseEntity<List<AppointmentResponse>> getByPatient(
	            @PathVariable Long patientId) {

	        return ResponseEntity.ok(appointmentService.getByPatient(patientId));
	    }

	    // Get appointments by doctor ID
	    @GetMapping("/doctor/{doctorId}")
	    public ResponseEntity<List<AppointmentResponse>> getByDoctor(
	            @PathVariable Long doctorId) {

	        return ResponseEntity.ok(appointmentService.getByDoctor(doctorId));
	    }
	}