package com.jsp.hospitalsystem.exception;

public class AlreadyExistException extends RuntimeException{
	public AlreadyExistException(String msg) {
		super(msg);
	}
}
