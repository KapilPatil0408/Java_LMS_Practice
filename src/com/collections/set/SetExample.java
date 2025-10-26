package com.collections.set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetExample {

	public static void main(String[] args) {
		HashSet<String> hashSet = new HashSet<String>();
		hashSet.add("Kapil");
		hashSet.add("Nikhil");
		hashSet.add("Katil");
		hashSet.add("Maril");
		hashSet.add("Kapil");
		hashSet.add("Kapil");
		System.out.println("Hash Set " + hashSet);

		LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
		linkedHashSet.add("Kapil");
		linkedHashSet.add("Nikhil");
		linkedHashSet.add("Katil");
		linkedHashSet.add("Maril");
		linkedHashSet.add("Kapil");
		linkedHashSet.add("Kapil");
		System.out.println("Linked HashSet " + linkedHashSet);

		TreeSet<String> treeSet = new TreeSet<String>();
		treeSet.add("Kapil");
		treeSet.add("Nikhil");
		treeSet.add("Katil");
		treeSet.add("Maril");
		treeSet.add("Kapil");
		treeSet.add("Kapil");
		System.out.println("Tree Set " + treeSet);

		System.out.println("======================");

		for (String data : treeSet) {
			System.out.println(data);
		}

		System.out.println("============== Iterator ===============");
		Iterator<String> dataIterator = hashSet.iterator();
		while(dataIterator.hasNext()) {
			System.out.println(dataIterator.next());
		}
		//isEmpty 
		System.out.println("Is SET empty: "+hashSet.isEmpty());
		
		//size
		System.out.println("size of SET: "+hashSet.size());
		
		//contains
		System.out.println("Contains "+ hashSet.contains("Kapil"));
		
		//remove
		System.out.println("remove "+ hashSet.remove("Kapil"));
		System.out.println(hashSet);
		
		
	}

}
