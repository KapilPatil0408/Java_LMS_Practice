package com.collections.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo2 {

	public static void main(String[] args) {

		HashMap<Emp, String> empHashMap=new HashMap<Emp, String>();
		Emp e1= new Emp(101, "Kapil");
		Emp e2= new Emp(102, "Nihkil");
		Emp e3= new Emp(103, "Namdev");
		Emp e4= new Emp(104, "Ramesh");

		empHashMap.put(e4, "Delhi");
		empHashMap.put(null, "Dhi");	
		empHashMap.put(null, "Di");
		
		empHashMap.put(e1, null);
		empHashMap.put(e2, null);
		
		System.out.println(empHashMap);
	}

}
