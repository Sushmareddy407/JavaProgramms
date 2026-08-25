package com.arrays;

import java.util.Scanner;

public class MaxNumberinarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int size=sc.nextInt();
		
		int[] arr=new int[size];
		
		System.out.println("Enter"+size+"elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Array elemnets are");
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+" ");
		}
	int max=arr[0];
	int index=0;
	for(int i=1;i<size;i++) {
		if(arr[i]>max)
			max=arr[i];
		index=i;
	}
	System.out.println();
	
	System.out.println("The max number in array is "+max);
	System.out.println("Index is "+index);
			
		
		
		

	}

}
