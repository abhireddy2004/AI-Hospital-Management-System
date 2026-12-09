package com.abhi.hospital_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class PatientRequest {
        @NotBlank(message = "Name is required")
        @Size(min = 3, max = 100,message = "Name must contain 3 to 100 characters")
	    private String name;
        
        @NotNull(message = " Age is required")
        @Min(value = 1, message = "Age must be atleast  1")
        @Max(value = 120,message = "Age connot exceed 120")
	    private Integer age;
        
        @NotBlank(message = "Disease is required")
	    private String disease;
        
        @NotBlank(message = "Gender is required")
	    private String gender;
        
        @NotBlank(message = "PhoneNumber is required")
        @Pattern(regexp = "[6-9]{10}$",
                            message = "Phone Number must contain exactly 10 digits")
	    private String phoneNumber;
	    
	    @NotBlank(message = "Email is required")
	    @Email(message = "Enter a vaild email address")
	    private String email;
	    
	    
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public Integer getAge() {
			return age;
		}
		public void setAge(Integer age) {
			this.age = age;
		}
		public String getDisease() {
			return disease;
		}
		public void setDisease(String disease) {
			this.disease = disease;
		}
		public String getGender() {
			return gender;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}
		public String getPhoneNumber() {
			return phoneNumber;
		}
		public void setPhoneNumber(String phoneNumber) {
			this.phoneNumber = phoneNumber;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
	    
	    
}
