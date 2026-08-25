package com.arrays;

import java.util.Scanner;

public class CopyArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter array size");
		int size=sc.nextInt();
		int[] arr=new int[size];
		
		System.out.println("Enter "+ size + "elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		
		}
		
		System.out.println("Array is");
for(int i=0;i<size;i++) {
	System.out.print(arr[i]+ " ");
}


int copy[] =new int[size];
System.out.println();
System.out.println("copy array is");
for(int i=0;i<size;i++) {
	copy[i]=arr[i];
	System.out.println(copy[i]+ " ");
}
		}

}
