package com.collectionsframework;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public class MapPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Integer,String> hm=new HashMap<Integer,String>();
		hm.put(12, "abc");
		hm.put(34, "asd");
		hm.put(78, "yui");
		hm.put(22, "hjk");
		hm.put(12, "abc");
		hm.put(null,null);
		System.out.println(hm);
		//retrival of keys
		System.out.println(hm.keySet());
		
		Set<Integer> keys=hm.keySet();
		for(Integer key:keys)
			System.out.println(key);
		
		
		
		
		//retrival of values
		
		Collection<String> values= hm.values();
		for(String value:values)
			System.out.println(value);
		
		
		System.out.println(hm.get(34));
		
		Set<Integer> keys1=hm.keySet();
		for(Integer key:keys1)
			System.out.println(key +" >>>>>>"+ hm.get(key));
		
		
		
	System.out.println(	hm.remove(34));
	System.out.println(	hm.containsKey(34));
	System.out.println(	hm.containsValue(34));	
	
	hm.put(23,"sdvbjh");
	
	//same as hashTable,linkedhashmap,hashmap,treemap
	
	}

}
