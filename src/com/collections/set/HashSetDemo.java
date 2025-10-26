package com.collections.set;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {

			Set<String> names= new HashSet<String>();
			names.add("Kapil");
			names.add("Nikhil");
			names.add("Kamil");
			names.add("Sehrish");
			System.out.println(names);
			System.out.println(names.contains("Nikhil"));
	}

}
