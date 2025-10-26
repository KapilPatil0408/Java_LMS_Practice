package com.demo;

public class Runner {

	public static void main(String[] args) {
		
		Person p=new Person("Kapil", 23);
//		p.setName("yadav");
//		p.setId(5);
				
		Person copyPerson= new Person(p); // copy constructor
		System.out.println(copyPerson.getName());
		System.out.println(copyPerson.getId());

	}

}
