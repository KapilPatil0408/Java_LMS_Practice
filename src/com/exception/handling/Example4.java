package com.exception.handling;

public class Example4 {

	public static void main(String[] args) {
		// Multiple try catch

		try {
			int a = 10 / 10;
			int a1[] = new int[2];
			System.out.println(a1[4]);
			Person p = null;
			System.out.println(p.getName());
		} catch (ArithmeticException | NullPointerException | ArrayIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());
		} 	
		finally {
			System.out.println("Hello in finally block");
		}
	}

}
