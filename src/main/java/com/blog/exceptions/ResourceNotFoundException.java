package com.blog.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException  extends RuntimeException{

	
	String resoucreName;
	String fieldName;
	long fieldValue;
	public ResourceNotFoundException(String resoucreName, String fieldName, long fieldValue) {
		super(String.format("%s not found with %s : %s",resoucreName,fieldName,fieldValue));
		this.resoucreName = resoucreName;
		this.fieldName = fieldName;
		this.fieldValue = fieldValue;
	}
	
	

	
	
}

