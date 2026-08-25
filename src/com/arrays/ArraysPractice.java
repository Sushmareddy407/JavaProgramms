package com.arrays;

public class ArraysPractice {
	
	int i=77;
	
	

	public static void main(String[] args) {
		
		int j[]=new int[6];
		j[0]=1;
		j[1]=4;
		j[2]=5;
		j[3]=7;
		j[4]=89;
		j[5]=878;
		
		j[5]=9876;
		
		int[] k= {23,5,4,456};
		int l[]=new int[] {4,6,89,32,56,65};
		
		
		System.out.println(j[5]);
		
//		for(int i=0;i<j.length;i++) {
//			System.out.println(j[i]);
//		}
		
		int i=0;
		while(i<j.length){
			System.out.println(j[i]);
			i++;
			
		}
		
	}

}
