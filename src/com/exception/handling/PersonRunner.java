package com.exception.handling;

public class PersonRunner {

	public static void main(String[] args) {

		Person p = null;
		Person p1 = null;
		try {
			p = new Person("Rahul 123", 34);
			p1= new Person("Ramesh", -125);
		}catch(InvalidNameException e) {
			System.out.println(e.getMessage());
		}
		System.out.println(p);
		
		System.out.println(p1);
		

	}

}
