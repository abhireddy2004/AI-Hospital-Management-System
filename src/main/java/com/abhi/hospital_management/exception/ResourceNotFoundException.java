package com.abhi.hospital_management.exception;

public class ResourceNotFoundException extends RuntimeException{
	
       public ResourceNotFoundException(String message) {
    	   super(message);
       }

}
