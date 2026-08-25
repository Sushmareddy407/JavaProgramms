package com.arrays;

import java.util.Scanner;

public class ArraysMerge {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of array");
		int size=sc.nextInt();
		int[] arr=new int[size];
		
		System.out.println("Enter"+ size+ "elements");
		for(int i=0;i<size;i++) {
			 arr[i]=sc.nextInt();
		}
		
		System.out.println("Array Elements are");
		for(int j=0;j<size;j++) {
			System.out.println(arr[j]+"");
		}
		
		
		System.out.println("Enter second array size");
		int size2=sc.nextInt();
		
		int[] arr1=new int[size2];
		
		System.out.println("Enter"+size2+"elements");
		for(int k=0;k<size2;k++) {
			arr1[k]=sc.nextInt();
		}
		
		System.out.println("Array elements are");
		for(int l=0;l<size2;l++) {
			System.out.println(arr1[l]+"");
		}
		
		int[] arr3 =new int[size+size2];
		
		for(int i=0;i<size;i++) {
			arr3[i]=arr[i];
		}
		
		for(int j=0;j<size2;j++) {
			arr3[size+j]=arr1[j];
		}
		
		System.out.println("merged elements are");
		
		for(int k=0;k<arr3.length;k++) {
			System.out.println(arr3[k]+"");
		}

	}

}
