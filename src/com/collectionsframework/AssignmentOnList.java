package com.collectionsframework;

import java.util.ArrayList;
import java.util.Arrays;

public class AssignmentOnList {
	public static void main(String[] args) {
		//WAP to print the sum and avg of elemnts present in the list
		//{4,5,0,9,8,10}
		
//		Integer[] arr = new Integer[] {4,5,0,9,8,10};
//		ArrayList<Integer> al = new ArrayList<Integer>(Arrays.asList(arr));
//		int sum=0;
//		for(Integer i:al) {
//			
//			sum=sum+i;
//			//System.out.println(sum);
//		}
//		System.out.println(sum);	
//		System.out.println(sum/al.size());
//		
		
		
		
		
		
		
		
		//2.WAP to print sum of even no
		
		//Integer[] arr = new Integer[] {4,5,0,9,8,10};
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(4);
		al.add(5);
		al.add(0);
		al.add(9);
		al.add(8);
		al.add(10);
		int sum=0;
		
		for(int i=0;i<al.size();i++) {
			if(al.get(i)%2==0)
			sum=sum+al.get(i);
			//System.out.println(sum);
	}
		System.out.println(sum);
}
}