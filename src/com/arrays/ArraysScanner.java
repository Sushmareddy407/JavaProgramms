package com.arrays;

import java.util.Scanner;

public class ArraysScanner {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array");
		int size=sc.nextInt();
		int[] k= new int[size];
		
		System.out.println("Enter "+ size + "elements");
		
		for(int i=0;i<size;i++) {
			k[i]=sc.nextInt();
		}
		
		System.out.println("Array elements are..");
		
		for(int i=0;i<size;i++) {
			System.out.print(k[i]+ " ");
		}
		

	}

}
