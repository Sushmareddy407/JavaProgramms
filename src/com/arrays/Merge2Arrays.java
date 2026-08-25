package com.arrays;

import java.util.Scanner;

public class Merge2Arrays {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter first array size");
		int size1 =sc.nextInt();
		int[] arr =new int[size1];
		
		
	System.out.println("Enter "+ size1 + " elements");	
		for(int i=0;i<size1;i++) {
			arr[i]=sc.nextInt();
		
		}
		
		System.out.println("Array elements are");
		for(int num :arr) {
			System.out.print(num+" ");
		}
		
		System.out.println();
		
		System.out.println("Enter second array size");
		int size2 =sc.nextInt();
		int[] arr1=new int [size2];
		
		System.out.println("Enter "+ size2+"elements");
		for(int j=0;j<size2;j++) {
			arr1[j]=sc.nextInt();
		}
		
		System.out.println("Array elements are");
		for(int num1 : arr1) {
			System.out.print(num1+ " ");
		}
		System.out.println();
		int[] arr3 =new int[arr.length+arr1.length];
		
		for(int k=0;k<arr.length;k++) {
			arr3[k]=arr[k];
		}
		
		for(int l=0;l<arr1.length;l++) {
			arr3[arr.length+l]=arr1[l];
		}
		
		for(int num3:arr3) {
			System.out.print("Merged array"+ num3 +" ");
		}
		

	}

}
