package com.string;

public class StringBufferMethods {
	public static void main(String[] args) {
		String str="Hello world"; // String intern pool
		
		StringBuffer sb= new StringBuffer("Hello world");
		
		//Length of string
//		System.out.println(str.length());
//		System.out.println(sb.length());
		
		//concat
		
//		System.out.println(str+123);
//		System.out.println(str.concat("123"));
//		
//		System.out.println(sb.append(123));
		
		//charAt
//		System.out.println(str.charAt(0));
//		System.out.println(sb.charAt(0));
		
		//idexOf
//		System.out.println(str.indexOf('e'));
//		System.out.println(str.indexOf("e"));
//
//		System.out.println(sb.indexOf("ello"));
		
		//lastIndexOF
//		System.out.println(str.lastIndexOf("o"));
//		System.out.println(sb.lastIndexOf("o"));
		
		//isEmpty
		//System.out.println(sb.isEmpty());
		
		//reverse
//		System.out.println(sb.reverse());
		
		//insert(int offset, string)
		System.out.println(sb.insert(5, " java"));
		
		//deleteCharAt()
	//	System.out.println(sb.deleteCharAt(4));
		
		//deleteCharAt()
	//	System.out.println(sb.delete(0,4));
		
		//replace(int star, int end, subString)
		System.out.println(sb.replace(0, 5, "Hi"));
		
		//capacity
		StringBuffer sb1=new StringBuffer();
		System.out.println(sb1.capacity());
		
		System.out.println(sb.capacity());
		
	}

}
