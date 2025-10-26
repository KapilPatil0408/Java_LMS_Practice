package com.cal;

public class Base extends Assessment{
	
	public static void add() {
		System.out.println("Add method from Base class");
	}
	
	public static void minus() {
		System.out.println("Minus method from Base class");
	}
	
	public static void minus(int a) {
		System.out.println("Minus Overloaded method from Base class");
	}

	public static void main(String[] args) {
		
		
		Base b= new Base();
		b.minus();
		b.minus(10);
	}

}
