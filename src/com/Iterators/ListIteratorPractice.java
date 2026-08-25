package com.Iterators;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;

public class ListIteratorPractice {

	public static void main(String[] args) {
		//It is only for list interface
		//bidirectional
		//read and write permission
		//advanced version of iterator
		Integer[] arr = new Integer[] {1,5,4,3,2,8};
		
		ArrayList<Object> al = new ArrayList<Object>(Arrays.asList(arr));
		System.out.println(al);
		System.out.println();
		
		ListIterator<Object>li=al.listIterator();
		while(li.hasNext())
			System.out.println(li.next());
		
		System.out.println();
		
		//li.add(32);
		//li.remove();
		while(li.hasPrevious())
			System.out.println(li.previous());
		
		
	
	}
	
}
