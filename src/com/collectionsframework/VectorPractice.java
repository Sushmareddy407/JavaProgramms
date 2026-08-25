package com.collectionsframework;

import java.util.Arrays;
import java.util.Vector;

public class VectorPractice {

	public static void main(String[] args) {
		
		/*creation of list
		 * addition of elements into the list..add
		 * retrieval of elements from the list..get
		 * deletion of elements..remove,removeAll,clear
		 * verification of elements..contains,containsAll
		 * updation of elements..set
		 * indexOf
		 * lastindexOf
		 * firstElement
		 * lastElement
		 * 
		 * 
		 * default capacity..10..when elements are not added to the list
		 * initial capacity..10
		 * duplicate elements ..yes
		 * allow null values..yes
		 * insertion order..yes
		 * sorted order..no
		 * random access of elements..yes
		 * synchronized..yes
		 * good at multithreading
		 * 
		 * 
		 */
		
		Vector<Integer> v1=new Vector<Integer>();
		v1.add(34);
		v1.add(23);
		v1.add(0,23);
		v1.add(36);
		
		
		
		Vector<Integer> v2=new Vector<Integer>();
		v2.add(36);
		v2.add(26);
		v2.add(0,83);
		v2.add(null);
		
		v1.addAll(v2);
		
		v1.set(0, 33);
		
		
		
		System.out.println(v1);
		
		//list to array
		
		Object[] arr=v1.toArray();
		System.out.println(Arrays.toString(arr));
		
		//array to list
		Object[] arr1=new Object[] {1,3,5,3,5};
		
		Vector v3=new Vector(Arrays.asList(arr1));
		System.out.println(v3);
		
	System.out.println(v3.size());
	System.out.println(v3.capacity());//here list ni array tho create chesam so ,size and capacity equal
	
	
	System.out.println(v1.size());
	System.out.println(v1.capacity());//but here list ni vector lo size 10 and capacity 10
	//if size 11..capacity will double 20
	
	
		
	}

}
