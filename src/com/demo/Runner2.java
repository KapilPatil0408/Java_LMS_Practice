package com.demo;

public class Runner2 {

	public static void main(String[] args) {
		// Emp e= new Emp("Kapil");

		Emp e1 = Emp.createAccountName("Kapil");
		System.out.println(e1.getName());
	}
}
