package com.jsp.hospitalsystem.exception;

public class NoRecordAvailableException extends RuntimeException{
	public NoRecordAvailableException() {
		
	}
public NoRecordAvailableException(String msg) {
		super(msg);
	}
}
