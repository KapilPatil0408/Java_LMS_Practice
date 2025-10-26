package com.exception.handling;

public class Example3 {

	public static void main(String[] args) {
		// Multiple try catch

		try {
			int a = 10 / 10;
			int a1[] = new int[2];
			System.out.println(a1[4]);
			Person p = null;
			System.out.println(p.getName());
		} catch (ArithmeticException e) {
			System.err.println(e.getMessage());
		} catch (NullPointerException e) {
			System.err.println(e.getMessage());
		}catch(ArrayIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());
		}

	}

}
