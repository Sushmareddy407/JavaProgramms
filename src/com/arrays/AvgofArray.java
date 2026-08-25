package com.arrays;

public class AvgofArray {

	public static void main(String[] args) {
		int sum=0;
		int[] i=new int[] {1,5,7,9,4,5};
		for(int j=0;j<i.length;j++) {
			sum=sum+i[j];
		}
		System.out.println(sum/i.length);
		System.out.println(sum);
	}

}
