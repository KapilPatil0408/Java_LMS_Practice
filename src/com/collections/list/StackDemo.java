package com.collections.list;

import java.util.Stack;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class StackDemo {

	public static void main(String[] args) {

		Stack<String> stack= new Stack<String>();
		
		// Add element inside the stack
		stack.push("Kapil");
		stack.push("Nikhil");
//		System.out.println(stack);
		
		for(String s:stack) {
			System.out.println(s);
		}
		
		for(int i=stack.size()-1; i>=0; i--) {
			System.out.println(stack.get(i));
		}

//		System.out.println("---------------------");
//		System.out.println(stack.size());
//		System.out.println(stack.peek());
//		//System.out.println(stack.pop());
//		//System.out.println(stack.pop());
//		System.out.println(stack.isEmpty());
//		System.out.println(stack);
//		System.out.println(stack.search("Kapil"));
	}

}
