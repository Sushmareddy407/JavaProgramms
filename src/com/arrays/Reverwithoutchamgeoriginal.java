package com.arrays;

import java.util.Scanner;

public class Reverwithoutchamgeoriginal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int size=sc.nextInt();
		
		int arr[] =new int[size];
		System.out.println("Enter " + size + " Elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}

		System.out.println("original array");
		for(int i=0;i<size;i++) {
			System.out.println(arr[i]+ " ");
		}
		
		System.out.println("Reverse array");
		for(int i=size-1;i>=0;i--) {
			System.out.println(arr[i]+ " ");
		}
	}

}
