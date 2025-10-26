package com.collections.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListMethodPractice {

	public static void main(String[] args) {

		LinkedList<String> namesList = new LinkedList<String>();

		// Add element in Linked List
		namesList.add("Katrina");
		namesList.add("Alia");
		namesList.add("Deepika");
		namesList.add("Kareena");
		namesList.add(null);
		namesList.add("Kareena");

		// Insert element at particular index in Linked List
		namesList.add(1, "Ranbir");

		// Remove the element from Linked List - Head Element
//		String data = namesList.remove();
//		System.out.println(data);

		// Remove Element form particular index
//		String temp = namesList.remove(1);
//		System.out.println(temp);
		// Remove Element form particular index
//		namesList.remove("Kareena"); // remove first occurrence of object

		System.out.println(namesList.get(3));

		// Updation
		String result = namesList.set(4, "Kapil"); // return old value back
		System.out.println("result " + result);

		boolean status = namesList.contains("Kapil");
		System.out.println(status);

		ArrayList<String> al = new ArrayList<String>();
		al.add("kapil");
		al.add("Damesh");
		al.add("Money");

		namesList.addAll(al);
		// namesList.clear();

		System.out.println(namesList.size());
		System.out.println(namesList);

//		for(int i=0; i<namesList.size(); i++) {
//			System.out.println(namesList.get(i));
//		}
//
//		for(String s: namesList) {
//			System.out.println(s);
//		}

//		Iterator<String> nameIterator = namesList.iterator();
//
//		while (nameIterator.hasNext()) {
//			String data = nameIterator.next();
//			System.out.println(data);
//		}

//		namesList.forEach(x -> System.out.println(x));
		
		namesList.forEach(System.out::println);
	}

}
