package com.collections.set;

import java.util.ArrayList;
import java.util.HashSet;

public class ConvertSetToList {

	public static void main(String[] args) {

		HashSet<String> hashSet = new HashSet<String>();
		hashSet.add("Kapil");
		hashSet.add("Nikhil");
		hashSet.add("Katil");
		hashSet.add("Maril");
		hashSet.add("Kapil");
		hashSet.add("Kapil");
		
		ArrayList<String> al= new ArrayList<String>(hashSet);
		System.out.println(al.get(0));
	}

}
