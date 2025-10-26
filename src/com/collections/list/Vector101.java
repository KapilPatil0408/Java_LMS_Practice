package com.collections.list;

import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class Vector101 {

	public static void main(String[] args) {

		Vector<Integer> vector = new Vector<Integer>();
		vector.add(10);
		
		//LEgacy method
		vector.addElement(20);
		vector.addElement(400);
		vector.addElement(256);
		vector.addElement(267);
		
		System.out.println(vector.firstElement());
		System.out.println(vector.lastElement());
		System.out.println(vector.elementAt(2));
		System.out.println(vector);
		
	//	vector.remove(3); // collection method
	//	System.out.println(vector);
	//	vector.removeElementAt(2);
	//	vector.removeElement(new Integer(20));
	//	System.out.println(vector);
		
		//Iteration!!!!
		
		System.out.println("----------------------");
		Iterator<Integer> vIterator= vector.iterator();
		
		while(vIterator.hasNext()) {
			System.out.println(vIterator.next());
		}

		Enumeration<Integer> veNum=vector.elements();
		while(veNum.hasMoreElements()) {
			System.out.println(veNum.nextElement());
		}
		
		//size of vector
		System.out.println(vector.size());
		vector.ensureCapacity(35);
		Integer data[]=vector.toArray(new Integer[0]);
		vector.copyInto(data);
		System.out.println(Arrays.toString(data));
		
	}

}
