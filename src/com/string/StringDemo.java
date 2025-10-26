package com.string;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=10;
		int y=10;
		
		String name="kapil";
		String name2="Kapil";
		
		System.out.println(name.hashCode());
		System.out.println(name2.hashCode());
		
		System.out.println(x==y);
		System.out.println(name==name2);
		System.out.println(name.equals(name2));
		System.out.println(name.equalsIgnoreCase(name2));

	}

}
