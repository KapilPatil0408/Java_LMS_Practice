package com.builder;

public class Runner {

	public static void main(String[] args) {
//		Emp e= new Emp("Kapil", 210,40000);
//		System.out.println(e);
		
		Emp e1= new Emp.Builder().name("nikhil").salary(20000).empId(230).build();
		System.out.println(e1);

	}

}
