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
import org.springframework.web.bind.annotation.RestController;
import com.abhi.hospital_management.dto.PatientRequest;
import com.abhi.hospital_management.dto.PatientResponse;
import com.abhi.hospital_management.service.PatientService;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
     private final PatientService patientService;
     
     public PatientController(PatientService patientService) {
    	 this.patientService = patientService;
     }
     
     // CREATE
     @PostMapping
     public PatientResponse add(@Valid @RequestBody PatientRequest patient) {
         return patientService.save(patient);
     }
     
     // UPDATE
     @PutMapping("/{id}")
     public PatientResponse update(
             @PathVariable Long id,
             @Valid @RequestBody PatientRequest patient) {

         return patientService.update(id, patient);
     }

     // GET ALL
     @GetMapping("/page")
     public ResponseEntity<Page<PatientResponse>> getAllPaginated(
    		 @RequestParam(defaultValue = "0")int page,
    		 @RequestParam(defaultValue = "5")int size,
    		 @RequestParam(defaultValue = "id")String sortBy,
    		 @RequestParam(defaultValue = "asc")String direction){
         
    	 Sort sort = direction.equalsIgnoreCase("desc")
    			 ? Sort.by(sortBy).descending():
    					 Sort.by(sortBy).ascending();
    	 
    	 Pageable pageable = PageRequest.of(page, size, sort);
    	 return ResponseEntity.ok(patientService.getAll(pageable));
     }

     // GET BY ID
     @GetMapping("/{id}")
     public PatientResponse getOne(@PathVariable Long id) {
         return patientService.getById(id);
     }

     // DELETE
     @DeleteMapping("/{id}")
     public ResponseEntity<Void> delete(@PathVariable Long id) {
         patientService.delete(id);
         return ResponseEntity.noContent().build();
     }
 }