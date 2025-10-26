package com.string;

public class StringMethodExamples {

	public static void main(String[] args) {
	
		String data="    apple    ";
		String data2="apple";
		
		//Equals and EqualsIgnoreCase 
		
//		System.out.println(data.hashCode());
//		System.out.println(data2.hashCode());
		
		//Method1
		System.out.println(data==data2);
		System.out.println(data.equals(data2));
		System.out.println(data.equalsIgnoreCase(data2));

		//Method2 length()
		System.out.println(data.length());
		
		//Method3 trim()
//		System.out.println(data);
//		System.out.println(data.hashCode());
		data=data.trim();
//		System.out.println(data.hashCode());
//		System.out.println(data);
//		System.out.println(data.length());
		
		//Method 4 & Method 5
		
		System.out.println(data.toLowerCase());
		System.out.println(data.toUpperCase());
		
	//	Method 6 concat
		System.out.println(data2+"456");
		System.out.println(data2.concat("456"));
		
//		Method 7 charAt()
		System.out.println(data2.charAt(3));
		
//		Method 8 contains()
		System.out.println(data2.contains("app"));
		
		
//		Method 9 isEmpty()
		System.out.println(data2.isEmpty());
		
		
	}

}
