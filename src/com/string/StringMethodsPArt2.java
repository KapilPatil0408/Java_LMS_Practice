package com.string;

import java.util.Arrays;

public class StringMethodsPArt2 {
	
	public static void main(String[] args) {
		// substring() method
		String data="Hello World Hi How are you ?";
		
		String result=data.substring(0, 5);
		System.out.println(result);
		
		// replace() method
		System.out.println(data.replace('l', 'L'));
		
		//indexOf() method
		
		System.out.println(data.indexOf('o')); //-- returns first occurance of index
		System.out.println(data.lastIndexOf('o'));  //-- returns first occurance of index
		
		//split() method
		String words[]=data.split(" ");
		System.out.println(Arrays.toString(words));
		
	}

}
