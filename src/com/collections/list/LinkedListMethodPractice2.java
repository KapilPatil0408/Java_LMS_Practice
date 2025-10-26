package com.collections.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListMethodPractice2 {

	public static void main(String[] args) {

		LinkedList<String> namesList = new LinkedList<String>();

		// Add element in Linked List
		namesList.add("Katrina");
		namesList.add("Alia");
		namesList.add("Deepika");
		namesList.add("Kareena");
		namesList.add(null);
		namesList.add("Kareena");
		namesList.add(1, "Ranbir");
		
		System.out.println(namesList);
		
		//Add element at start of List
		namesList.addFirst("Nitin");
		System.out.println(namesList);
		
		namesList.addLast("Nitin"); //simmilar to add method from list
		System.out.println(namesList);
		
		String data=namesList.removeFirst();
		System.out.println(data);
		System.out.println(namesList);
		
		data=namesList.removeLast();
		System.out.println(data);
		System.out.println(namesList);
		
		System.out.println(namesList.getFirst());
		System.out.println(namesList.getLast());
		
		boolean status= namesList.offerFirst("damesh");
		System.out.println(namesList);
		System.out.println(status);
		
		status= namesList.offerLast("damesh");
		System.out.println(namesList);
		System.out.println(status);
		
		String pollFirstElement= namesList.pollFirst(); // returns first Element removed
		System.out.println(pollFirstElement);
		System.out.println(namesList);
		
		String pollLastElement= namesList.pollLast(); // returns last Element removed
		System.out.println(pollLastElement);
		System.out.println(namesList);
		
		String peekElement= namesList.peekFirst(); // returns first Element not removing element
		System.out.println(peekElement);
		System.out.println(namesList);
		
		String peekLastElement= namesList.peekLast(); // returns last Element not removing element
		System.out.println(peekLastElement);
		System.out.println(namesList);
		
		namesList.push("PUSH");
		System.out.println(namesList);
		
		namesList.pop();
		System.out.println(namesList);
	}

}
