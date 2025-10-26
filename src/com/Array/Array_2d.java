package com.Array;

import java.util.Arrays;

public class Array_2d {

	public static void main(String[] args) {

		int b[][] = new int[3][2];
		b[0][0] = 10;
		b[0][1] = 20;
		b[1][0] = 30;
		b[1][1] = 40;
		b[2][0] = 50;
		b[2][1] = 60;

		for (int i = 0; i < b.length; i++) {
			for (int j = 0; j < b[0].length; j++) {
				System.out.print(b[i][j]+" ");		 
			}
			System.out.println("");
		}
		
		
		// using toString method to print array
		for (int i = 0; i < b.length; i++) {
		System.out.println(Arrays.toString(b[i]));
		}

	}

}
