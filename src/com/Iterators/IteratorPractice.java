package com.Iterators;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map.Entry;

public class IteratorPractice {

	public static void main(String[] args) {
		//Iterator is same as Enumeration
		//legacy classes+new classes
		//one direction..in this we can remove the elements
		//ready only
		
		Integer[] arr = new Integer[] {1,5,4,3,2,8};
		
		ArrayList<Object> al = new ArrayList<Object>(Arrays.asList(arr));
		System.out.println(al);
		System.out.println();
		
		Iterator<Object>i=al.iterator();
//		while(i.hasNext())
//			System.out.println(i.next());
		
		
		//multiple elements remove
//		while(i.hasNext()) {
//			i.next();
//		i.remove();}
//		System.out.println(al);

		//single element remove cheyadaniki
		i.next();
		i.remove();
	System.out.println(al);
	
	
	//vector ki kuda same
	
	//but hashmap ki different
	//map interface collection interface nunchi radu...
	//collection framework 2 typrs..1.collection interface   2. Map
	//ee iterator,list iterator evi only collection interface ni matrame iterate chestai
	
	//but we can use this by using keyset and values
	
	HashMap<Integer,String> s1 = new HashMap<Integer,String>();
	s1.put(72,"Ram");
	s1.put(32,"Sam");
	s1.put(100,"Arjun");
	s1.put(300,"Nirvik");
		
	Iterator<Integer> i1=s1.keySet().iterator();
	while(i1.hasNext())
		System.out.println(i1.next());
	
	
	Iterator<String> i11=s1.values().iterator();
	while(i11.hasNext())
		System.out.println(i11.next());
		
	
	

	Iterator<Entry<Integer, String>> i111=s1.entrySet().iterator();
	while(i111.hasNext())
		System.out.println(i111.next());
		s1.entrySet().iterator();
		
		
		
	}

}
