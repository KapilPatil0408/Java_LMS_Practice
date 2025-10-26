package com.exception.handling;

public class Example1 {

	// simple try catch
	
	public static void main(String[] args) {
		
	
	try {
		int a= 10/0;
	}catch(ArithmeticException e) {
		System.err.println(e.getMessage());
	}
}
}