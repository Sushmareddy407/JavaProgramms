package com.collectionsframework;

import java.util.HashSet;

public class SetPractice {

	public static void main(String[] args) {
		HashSet<Integer> hs=new HashSet<Integer>();
		//it doesnot allow null and duplicate values
		//hashset..hashmap
		hs.add(45);
		hs.add(33);
		hs.add(78);
		hs.add(45);
		
System.out.println(hs);//random order

//same as linkedHashset...insertion order
//treeset..sorted order

	}

}
