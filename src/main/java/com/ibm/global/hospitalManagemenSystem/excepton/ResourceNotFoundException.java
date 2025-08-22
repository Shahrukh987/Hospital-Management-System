package com.ibm.global.hospitalManagemenSystem.excepton;

public class ResourceNotFoundException extends RuntimeException{

	String message;

	public ResourceNotFoundException(String message) {
		super(message);
		
	}
	
}
