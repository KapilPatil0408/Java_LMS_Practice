package com.arrayofobject;

public class ContactRunner {

	public static void main(String[] args) {

//		Contact c1= new Contact("Kapil","7028582296");
//		System.out.println(c1);
		
		Contact c[]= new Contact[3];
		c[0]= new Contact("Kapil","7028582296");
		c[1]= new Contact("Nikhil","7028582200");
		c[2]= new Contact("kallli","7028582000");
		
		for(Contact x:c) {
			System.out.println(x);
		}

	}

}
