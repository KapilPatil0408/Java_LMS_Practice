package com.collections.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IterationForArrayList {

	public static void main(String[] args) {

		List<Integer> numberList = new ArrayList<Integer>();
		numberList.add(10);
		numberList.add(20);
		numberList.add(30);
		numberList.add(40);

		System.out.println(numberList.size());

		// Iterate over array list using normal for loop
		/*
		 * for(int index=0; index<numberList.size();index++) {
		 * System.out.println(numberList.get(index)); }
		 */

		// Iterate Over array list using for each loop
		/*
		 * for (Integer no : numberList) { System.out.println(no); }
		 */
		
		
		/*
		 * Iterator<Integer> numberListIterator = numberList.iterator();
		 * while(numberListIterator.hasNext()) {
		 * System.out.println(numberListIterator.next()); }
		 */
		
		// for each method from the iterable!!!   used for List not the iterator
//		numberList.forEach(x -> System.out.println(x));
		
		//:: Method reference 
//		numberList.forEach(System.out::println);
		
		Iterator<Integer> numberListIterator= numberList.iterator();
		numberListIterator.forEachRemaining(x -> System.out.println(x));

	}

}
