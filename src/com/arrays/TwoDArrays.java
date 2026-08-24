package com.arrays;

public class TwoDArrays {

	public static void main(String[] args) {
//		int [][] arr= {
//				{1,2,3},
//				{2,6,8},
//				{5,8,9}
//		};
//		
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr[i].length;j++) {
//				System.out.print(arr[i][j]+" ");
//			}
//			System.out.println();
//		}
		
		int [][]arr=new int[4][5];
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
			arr[i][j]=(int)(Math.random()*10);
			System.out.print(arr[i][j] + " ");
			
		}
			System.out.println();
			
		}
		

	}

}
