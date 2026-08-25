package com.collectionsframework;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListPractice {

	public static void main(String[] args) {
	ArrayList<Integer> al =new ArrayList<Integer>();
	al.add(34);
	al.add(45);
	
	System.out.println(al.size());
	System.out.println(al);
	
	
	Integer[]arr=new Integer[] {1,2,4,5,7};
	
	ArrayList<Integer>  al1 =new ArrayList<>(Arrays.asList(arr));
	System.out.println(al1);                            
	System.out.println(al1);
	
	
		//vector lo list create cheyagnae intial capacity..10 unatdi but arraylist lo 0 untadi
	//after adding elements capacity 10 unatdi
	//elememts 10 kanna ekkuva unte size 50%increment avthundi ante 15
	
	
	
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
	 * default capacity..0.when elements are not added to the list
	 * initial capacity..10
	 * duplicate elements ..yes
	 * allow null values..yes
	 * insertion order..yes
	 * sorted order..no
	 * random access of elements..yes
	 * synchronized..no...but we can use collections.synchronisedList()
	 * good at adding/deleting...data store and data retrive
	 */
	
	
	for(int i=0;i<al.size();i++) {
		System.out.println(al.get(i));
		
	}
	
	for(Integer i1:al1)
		System.out.println(i1);
	}
	
	
//	

	
	

}


