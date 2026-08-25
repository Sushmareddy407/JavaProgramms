
package com.collectionsframework;

import java.util.Stack;

public class StackPractice {
public static void main(String[] args) {
	

	Stack<Integer> s1=new Stack<Integer>();
	
	s1.add(34);
	//same as vector..it follows LIFO--last in first out
	s1.add(23);
	s1.add(56);
	s1.add(26);
	
	//this stack has 4 additional methods...1.push  2.pop  3.peek   4.search
	
	s1.push(33);
	
	System.out.println(s1);
	System.out.println(s1.peek());
	
	System.out.println(s1);
	
	System.out.println(s1.pop());
	System.out.println(s1);
	
	System.out.println(s1.search(34));
	System.out.println(s1.search(23));
	
	System.out.println(s1.indexOf(34));
	
	
}
}