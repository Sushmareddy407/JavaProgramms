package com.arrays;

public class SecondSmallest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr=new int[] {2,4,7,9,4,1};
		int Smallest=Integer.MAX_VALUE;
		int SecondSmallest=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<Smallest) {
				SecondSmallest=Smallest;
				Smallest=arr[i];
			}else if(arr[i]<SecondSmallest && arr[i]!=Smallest) {
				SecondSmallest=arr[i];
			}
		}
		System.out.println(Smallest);
		System.out.println(SecondSmallest);

	}

}
