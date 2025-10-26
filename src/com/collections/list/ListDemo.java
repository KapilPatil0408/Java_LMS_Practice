package com.collections.list;

import java.util.*;

public class ListDemo {
	
	public static void main(String[] args) {
	
		List al= new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(10);
		al.add("jatin");
		al.add(null);
		al.add(10.5);
		al.add(true);
		System.out.println(al);
		System.out.println(al.size());
		int x=(Integer)al.get(0);
		System.out.println("x "+ x);
	}

}
