package com.arrays;

public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= new int[]{1,2,4,7,8,8};
		
		//int[] arr;
		//int arr[];
		//int arr[]={1,2,5,6,8};
		//int[] arr=new int[]{1,4,6,6,8};
		//int[] arr=new int[5];
		
		int Largest=Integer.MIN_VALUE;
		int SecondLargest=Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>Largest) {
				SecondLargest=Largest;
				Largest=arr[i];
			}
			else if(arr[i]>SecondLargest && arr[i]!=Largest) {
				SecondLargest=arr[i];
			}
		}
		System.out.println(Largest);
		System.out.println(SecondLargest);

	}

}
