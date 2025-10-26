package com.demo;

import java.util.ArrayList;
import java.util.List;

public class Assement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//	1. My name is Kapil —> Kapil is name My —> Ka pili sn amemy

		
		// I have arrayList like [Test1, Test2, Test3, Test4, Test5] Write a Program to replace the "Test2" with string "ReplacedTest"
		
		List<String> list= new ArrayList();
		list.add("Test1");
		list.add("Test2");
		list.add("Test3");
		list.add("Test4");
		list.add("Test5");
		
		System.out.println(list);
		
//		for(int i=0; i<list.size();i++) {
//			if(list.get(i).equalsIgnoreCase("Test2")) {
//				list.add("ReplacedTest");
//			}
//		}
		list.remove(1);
		System.out.println(list);
		list.add(1, "ReplacedTest");
		System.out.println(list);
		
		list.add("Test6");
		System.out.println(list);
		
		
		
		
//		String input="My name is Kapil";
//		
//		String inputArray[]=input.split(" ");
//		String reverseString="";
//		
//		for(int i=inputArray.length-1; i>=0; i--) {
//			
//			
//			reverseString= reverseString+inputArray[i]+" ";
//		}
//		
//		System.out.println(reverseString);
//	
		
		
		
	}

}
