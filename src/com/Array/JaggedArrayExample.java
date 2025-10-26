package com.Array;

public class JaggedArrayExample {
	public static void main(String[] args) {
		
		int j[][] = new int[3][];
		j[0]= new int[] {1,3,4};
		j[1]= new int[] {5};
		j[2]= new int[] {6,7};
		
		for(int i=0; i<j.length; i++) {
			for(int k=0; k<j[i].length; k++) {
				System.out.print(j[i][k]+ " ");
			}
			System.out.println("");
		}
		
	}

}
