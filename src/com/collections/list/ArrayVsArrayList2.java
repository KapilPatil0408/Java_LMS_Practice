package com.collections.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayVsArrayList2 {

	public static void main(String[] args) {

		int numbers[]= new int[5];
		
		ArrayList<Integer> al= new ArrayList<Integer>();
		
		numbers[0]=10;
		numbers[1]=20;
		numbers[2]=30;
		numbers[3]=40;
		numbers[4]=50;
		
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		al.add(20);
			
		System.out.println(Arrays.toString(numbers));
		System.out.println("Array length: "+numbers.length);
		
		System.out.println(al);
		System.out.println("Array List size: "+al.size());
		
		
		al.add(1,55);
		System.out.println(al);
		System.out.println("Array List size: "+al.size());
		
		al.set(0, 45);
		System.out.println(al);
		System.out.println("Array List size: "+al.size());
		
		al.remove(0);
		System.out.println(al);
		System.out.println("Array List size: "+al.size());

		
		al.remove(new Integer(40));
		System.out.println(al);
		
		
		int index=al.indexOf(20);
		System.out.println("Index of 20: "+index);
		
		int lastIndex=al.lastIndexOf(20);
		System.out.println("Last index of 20: "+lastIndex);
		
		
		Collections.sort(al);
		System.out.println(al);
		
		Collections.reverse(al);
		System.out.println(al);
		
	}

}
