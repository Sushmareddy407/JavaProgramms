package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysPractice {

	public static void main(String[] args) {
//		int [] j= {1,4,5,6,2};
//		
//		int[] k=new int[] {1,2,3,4,5};
//		
//		
//		int [] arr=new int[6];
//		arr[0]=1;
//		arr[1]=2;
//		arr[2]=3;
//		arr[3]=4;
//		arr[4]=5;
//		arr[5]=6;
//		System.out.println(arr[3]);
//		
//		for(int i=0;i<arr.length;i++) {
//			System.out.print(arr[i]);
//		}
//		
//		System.out.println();
//		//print the sum of integers in integer array
//		
//		int [] a= {2,5,1,9,6};
//		int sum=0;
//		for(int i=0;i<a.length;i++) {
//			sum=sum+a[i];
//		}
//		
//		System.out.println(sum);
//		System.out.println(sum/a.length);

//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter array size");
//		int arrSize=sc.nextInt();
//		
//		int [] arr1= new int[arrSize];
//		
//		
//		
//		System.out.println("Enter the values into the array");
//		for(int i=0;i<arrSize;i++) {
//			arr1[i]=sc.nextInt();
//		}
//		System.out.println(Arrays.toString(arr1));
//		int sum=0;
//		for(int i=0;i<arrSize;i++) {
//			sum=sum+arr1[i];
//		}
//		System.out.println(sum);
//		System.out.println(sum/arrSize);
//		sc.close();

//		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the size of 1 array");
//		int arrSize1=sc.nextInt();
//		
//		int[] arr1=new int[arrSize1];
//		
//		System.out.println("Enter the values into 1 array");
//		for(int i=0;i<arrSize1;i++) {
//			arr1[i]=sc.nextInt();
//		}
//		System.out.println(Arrays.toString(arr1));
//		
//		
//		
//		System.out.println("Enter the size of 2 array");
//		int arrSize2=sc.nextInt();
//		
//		int[] arr2=new int[arrSize2];
//		
//		System.out.println("Enter the values into 2 array");
//		for(int i=0;i<arrSize2;i++) {
//			arr2[i]=sc.nextInt();
//		}
//		System.out.println(Arrays.toString(arr2));
//		sc.close();
//		
//		
//		
//		int arr3[]=new int[arrSize1+arrSize2];
//		for(int i=0;i<arrSize1;i++) {
//			arr3[i]=arr1[i];
//		}
//		for(int i=0;i<arrSize2;i++) {
//			arr3[i+arrSize1]=arr2[i];
//		}
//		
//		System.out.println(Arrays.toString(arr3));

		// max number in array
//		int [] arr = {2,5,8,9,5};
//		int max=0;
//		int index=0;
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i]>max) {
//				max=arr[i];
//			index=i;
//		}
//		}
//		System.out.println(max );
//		System.out.println(index);

		// min length word
//		
//		String[] arr = {"Lakshitha","Nirvik Arjun Reddy","Shiva","Geetha"};
//		
//		String minLengthWord=arr[0];
//		int index=0;
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i].length()<minLengthWord.length()) {
//				minLengthWord=arr[i];
//				index=i;
//			}
//		}
//		System.out.println(minLengthWord);
//		System.out.println(index);

//		//reverse array
//		
//		String[] arr = {"Lakshitha","Nirvik Arjun Reddy","Shiva","Geetha"};
//		int a=0;
//		int b=arr.length-1;
//	while(a<b) {
//		String temp=arr[a];
//		 arr[a]=arr[b];
//		 arr[b]=temp;
//		 a++;
//		 b--;
//	}
//		
//			 System.out.println(Arrays.toString(arr));
		
		
		
		
		
		
//		//duplicate elements in array
//		int [] a= {2,6,9,2,5,8,5,7};
//		for(int i=0;i<a.length;i++) {
//			for(int j=i+1;j<a.length;j++) {
//				if(a[i]==a[j])
//					System.out.println(a[i]);
//			}
//		}
		
		
//		
//		//find largest and smallest number
//		int [] a= {27,2,11,7,4,9,3,5,8,24,256};
//		int max=a[0];
//		int min=a[0];
//		int index1=0;
//		int index2=0;
//		
//		for(int i=0;i<a.length;i++) {
//			if(a[i]>max) {
//				max=a[i];
//				index1=i;
//			}else if(a[i]<min) {
//				min=a[i];
//				index2=i;
//			}
//			
//			
//		}
//		System.out.println(max);
//		System.out.println(index1);
//		System.out.println(min);
//		System.out.println(index2);		
//
//	}
		
		
		
		
		
		
		
		
//		//common elements b/w 2 arrays
//		int [] a= {2,5,7,9,6,5,3,4};
//		int [] b= {7,9,4,7,3,2,6,1};
//		
//		for(int i=0;i<a.length;i++) {
//			for(int j=0;j<b.length;j++) {
//			
//			if(a[i]==b[j]) {
//				System.out.print(a[i]);
//				break;
//			}
//		}}
		
		
		//to  reverse elements
//		
//		int a[]= {2,7,9,2,4,5,3,9};
//		int b=0;
//		int c=a.length-1;
//		
//			while(b<c) {
//				int temp=a[b];
//				a[b]=a[c];
//				a[c]=temp;
//				
//				b++;
//				c--;
//				
//			}
//			
//		
//		System.out.println(Arrays.toString(a));
		
		
		//remove duplicates
		
//		int[] a= {1,2,8,3,2,7,8,9,5,4};
//		
//		for(int i=0;i<a.length;i++) {
//			int j;
//			for( j=0;j<i;j++) {
//				
//				if(a[i]==a[j]) {
//					break;
//				}
//			}
//			if(i==j) {
//				System.out.print(a[i]+" ");
//			}
//				
//		}
		
		
		
		//find first and second largest
		
//		int[] a= {2,5,9,34,5,0,8,1,44};
//		
//		int firstLargest=a[0];
//		int secondLargest=a[0];
//		
//		for(int i=0;i<a.length;i++) {
//			if(firstLargest<a[i]) {
//				secondLargest=firstLargest;
//				firstLargest=a[i];
//			}else if(secondLargest<a[i]) {
//				secondLargest=a[i];
//			}
//		}
//		
//		System.out.println(firstLargest);
//		System.out.println(secondLargest);
		
		
		
		//adding 2 matrices
//		
//		Scanner sc = new Scanner(System.in);
//		
//		System.out.println("Enter the rows of first matrix");
//		int firstrows=sc.nextInt();
//		
//		System.out.println("Enter the columns of first matrix");
//		int firstcolumns=sc.nextInt();
//		int [][] a= new int[firstrows][firstcolumns];
//		System.out.println("Enter the elements into the matrix");
//		for(int i=0;i<firstrows;i++) {
//			for(int j=0;j<firstcolumns;j++) {
//				a[i][j]=sc.nextInt();
//			}
//		}
//				
//				for(int i=0;i<firstrows;i++) {
//					for(int j=0;j<firstcolumns;j++) {
//						System.out.println(" "+a[i][j]);
//					}
//					
//				}
//				
//			
//				System.out.println("Enter the rows of second matrix");
//				int secondrows=sc.nextInt();
//				
//				System.out.println("Enter the columns of second matrix");
//				int secondcolumns=sc.nextInt();
//				int [][] b= new int[secondrows][secondcolumns];
//				System.out.println("Enter the elements into the matrix");
//				for(int i=0;i<secondrows;i++) {
//					for(int j=0;j<secondcolumns;j++) {
//						b[i][j]=sc.nextInt();
//				
//			}
//		}
//				
//				for(int i=0;i<secondrows;i++) {
//					for(int j=0;j<secondcolumns;j++) {
//						System.out.println(" "+b[i][j]);
//					}
//					
//				}
//				
//				
//				int c[][]=new int [firstrows][firstcolumns];
//				for(int i=0;i<firstrows;i++) {
//					for(int j=0;j<firstcolumns;j++) {
//						
//						c[i][j]=a[i][j]+b[i][j];
//						System.out.println(c[i][j]);
//					}
//				}
				
				//martix subtraction is same as above just keep -
		
		
//		
//		//max element in each row of matrix
//		
//		int[][] a= {
//				{1,2,3},
//			     {2,3,4},
//			     {3,4,5}
//				
//		};
//		
//		
//		for(int i=0;i<a.length;i++) {
//			int max=a[i][0];
//			
//			for(int j=1;j<a[0].length;j++) {
//				if(a[i][j]>max)
//					max=a[i][j];
//			}
//			System.out.println((max));		
//			
//		}
			
		
		//find second smallest
		
		int[] a= {2,3,1,0,-1,4,8,9,7,4,5};
		int firstSmallest=Integer.MAX_VALUE;
		int secondSmallest=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++) {
			if(firstSmallest>a[i]) {
				secondSmallest=firstSmallest;
				firstSmallest=a[i];
			}else if(secondSmallest>a[i])
				secondSmallest=a[i];
				
		}
		
		System.out.println(secondSmallest);
				
	/*
	 * An array is a data structure in Java used to store multiple values of the
	 * same type in a single variable.
	 * 
	 * Why use arrays?
	 * 
	 * To store data of the same type together.
	 * 
	 * To access elements using index (zero-based).
	 */

	}}
