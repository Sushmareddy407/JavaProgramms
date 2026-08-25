package com.Iterators;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import java.util.Stack;
import java.util.Vector;

public class EnumerationPractice {

	public static void main(String[] args) {
		//Enumeration,Iterator,ListIterator
		//these are used for iterating collection of legacy objects
		//legacy objects are which are on version 1.0
		//stack,vector,Dictionary,properties,hashtable
		//Dictionary is a abstract class which extends hashmap
		
		
		Vector<Integer> v = new Vector<Integer>();
		v.add(5);
		v.add(6);
		v.add(72);
		v.add(90);
		
		Enumeration<Integer> e=v.elements();
		//hasmoreelement
		//nextelement
		while(e.hasMoreElements())
			System.out.println(e.nextElement());
		

		
		
		System.out.println();
		
		Stack<Integer> s = new Stack<Integer>();
		s.add(72);
		s.add(6);
		s.add(5);
		s.add(90);
		
		Enumeration<Integer> e1=s.elements();
		//hasmoreelement
		//nextelement
		while(e1.hasMoreElements())
			System.out.println(e1.nextElement());
		
		
		Hashtable<Integer,String> s1 = new Hashtable<Integer,String>();
		s1.put(72,"Ram");
		s1.put(32,"Sam");
		s1.put(100,"Arjun");
		s1.put(300,"Nirvik");
		
		Enumeration<String> e11=s1.elements();
		//hasmoreelement
		//nextelement
		while(e11.hasMoreElements())
			System.out.println(e11.nextElement());
		
		
		
		
		Properties prop = new Properties();
		prop.setProperty("34", "ram");
		prop.setProperty("23", "sam");
		prop.setProperty("56", "arun");
		prop.setProperty("89", "arjun");
		
		Enumeration<Object>e2=prop.elements();
		while(e2.hasMoreElements())
		System.out.println(e2.nextElement());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

	}


