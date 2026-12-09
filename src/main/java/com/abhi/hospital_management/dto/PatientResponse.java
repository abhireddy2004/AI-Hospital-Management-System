package com.abhi.hospital_management.dto;

public class PatientResponse {
       
	    private Long id;
	    
	    public void setId(Long id) {
			this.id = id;
		}
	
	    private String name;
	    private Integer age;
	    private String disease;
	    private String gender;
	    private String phoneNumber;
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
		public Long getId() {
			return id;
		}
	    
	    
}
