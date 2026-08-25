package com.arrays;

import java.util.Scanner;

public class EvenCountinArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter array size");
		
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter " + size + "array elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
			
		}
		
		System.out.println("Array is");
		int count=0;
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+ " ");
		
		
		if(arr[i]%2==0) {
			count++;
			
		}
		
		}
		System.out.println();
		System.out.println(count);
	}

}
