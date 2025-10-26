package com.Array;

import java.util.Arrays;

public class Demo2 {

	public static void main(String[] args) {
//		int marks[] = new int[3];
//		 marks[0]=7;
//		 marks[1]=8;
//		 marks[2]=9;
		
		int marks[]= {7,8,9};
//		System.out.println(marks);
//		
//		for(int i=0; i<marks.length; i++) {
//			System.out.println(marks[i]);
//		}
		
		for(int temp : marks) {
			System.out.println(temp);
		}

		System.out.println(Arrays.toString(marks));
	}

}
