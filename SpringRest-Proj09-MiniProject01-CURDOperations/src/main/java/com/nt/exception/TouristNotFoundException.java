package com.nt.exception;

@SuppressWarnings("serial")
public class TouristNotFoundException extends Exception {

	// Constructor
	public TouristNotFoundException(String msg) {
		super(msg);
	}

	// Optional: Custom toString()
	@Override
	public String toString() {
		return "TouristNotFoundException : " + getMessage();
	}
}