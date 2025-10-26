package com.collections.list;

import java.util.ArrayList;

public class ContactRunner {

	public static void main(String[] args) {

		Contact contactOne = new Contact("Kapil", "7028582296");
		Contact contactTwo = new Contact("Sharad", "9922345400");
		Contact contactThree = new Contact("Sham", "7276067336");

		ArrayList<Contact> al = new ArrayList<Contact>();
		al.add(contactOne);
		al.add(contactTwo);
		al.add(contactThree);
		al.add(new Contact("Retul", "8988876798"));

		al.forEach(System.out::println);

		// Update Contact !!!

		int contactIndex = -1;
		
		for(int index=0; index< al.size(); index++) {
			Contact result= al.get(index);
			if(result.getName().equalsIgnoreCase("Kapil")) {
				contactIndex=index;
				break;
			}
		}
		System.out.println("Contact Found @: "+contactIndex);
		
		if(contactIndex !=-1) {
			al.set(contactIndex, new Contact("Kapil Patil", "9765760910"));
		}
		
		al.forEach(System.out::println);
		
		
		// remove contact !!!

		int contactRemoveIndex = -1;
		
		for(int index=0; index< al.size(); index++) {
			Contact result= al.get(index);
			if(result.getName().equalsIgnoreCase("Sharad")) {
				contactRemoveIndex=index;
				break;
			}
		}
		System.out.println("Contact Found @: "+contactRemoveIndex);
		
		if(contactIndex !=-1) {
			al.remove(contactRemoveIndex);
		}
		
		al.forEach(System.out::println);
	}
}
