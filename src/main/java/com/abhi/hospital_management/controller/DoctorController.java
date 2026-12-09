package com.abhi.hospital_management.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abhi.hospital_management.dto.DoctorRequest;
import com.abhi.hospital_management.dto.DoctorResponse;
import com.abhi.hospital_management.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorService doctorService;
    
    public DoctorController(DoctorService doctorService) {
    	this.doctorService = doctorService;
    }
    
    
    @PostMapping
    public DoctorResponse add(@Valid @RequestBody DoctorRequest doctor) {
    	return doctorService.save(doctor);
    }
    
    
    @PutMapping("/{id}")
    public DoctorResponse update(@PathVariable Long id,@Valid @RequestBody DoctorRequest doctor) {
    	return doctorService.update(id, doctor);
    }
    
    
    // GET ALL
    @GetMapping("/page")
    public ResponseEntity<Page<DoctorResponse>> getAllPaginated(
   		 @RequestParam(defaultValue = "0")int page,
   		 @RequestParam(defaultValue = "5")int size,
   		 @RequestParam(defaultValue = "id")String sortBy,
   		 @RequestParam(defaultValue = "asc")String direction){
        
   	 Sort sort = direction.equalsIgnoreCase("desc")
   			 ? Sort.by(sortBy).descending():
   					 Sort.by(sortBy).ascending();
   	 
   	 Pageable pageable = PageRequest.of(page, size, sort);
   	 return ResponseEntity.ok(doctorService.getAll(pageable));
    }
    
    
    @GetMapping("/{id}")
    public DoctorResponse getById(@PathVariable Long id) {
   	 return doctorService.getById(id);
    }
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>  delete(@PathVariable Long id) {
    	doctorService.delete(id);
     return ResponseEntity.noContent().build();
    }
    
}
