package com.arrays;

import java.util.Scanner;

public class Minlenghtwordinarray {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter array size");
		int size=sc.nextInt();
		sc.nextLine();
		String[] arr =new String[size];
		
		System.out.println("Enter "+ size + "words");
		for(int i=0;i<size;i++) {
			 arr[i]=sc.nextLine();
		}
		
		System.out.println("Array is");
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+" ");
		}
		
		String min=arr[0];
		int minlength=arr[0].length();
		
		for(int i=0;i<size;i++) {
			if(arr[i].length()<minlength) {
				minlength=arr[i].length();
			min=arr[i];
			}
		}
		System.out.println();
		System.out.println(min);
		System.out.println(minlength);
		
	}

}
