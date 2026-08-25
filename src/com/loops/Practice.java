package com.loops;

public class Practice {

	public static void main(String[] args) {
	
//		for(int i=1;i<=10;i++ ) {
//			System.out.println(i);
//		}
//		int i=1;
//		while(i<=10) {
//			System.out.println(i);
//			i++;
//		}
//		int i=1;
//		while(i<=20) {
//			if(i%2!=0)
//			System.out.println(i);
//			i++;
//		}
		
// for(int i=50;i<=100;i++)
//	 System.out.println(i);

		
//		for(char c='A';c<='Z';c++) {
//			System.out.println(c);
//		}
//		char c='a';
//		while(c<='z') {
//			System.out.println(c);
//			c++;
//		}
//		
//		for(int i=-10;i<=10;i++) {
//			System.out.println(i);
//		}
//		
//		int sum=0;
//		for(int i=1;i<=10;i++) {
//			sum=sum+i;
//			
//		}
//		System.out.println(sum);
//		int i=1;
//		int sum=0;
//		while(i<=100) {
//			if(i%2==0) {
//				sum+=i;
//			}
//			i++;
//		}
//		System.out.println(sum);
		
//		int i=1;
//		int sum=0;
//		while(i<=100) {
//			sum+=i;
//			i+=2;
//		}
//		System.out.println(sum);
		
		//t i=1;
//		int count=0;
//		for(int i=1;i<=100;i++) {
//		if(	i%2==0){
//			count++;
//		}
//	
//	}
//		System.out.println(count);
		
//		int i=1;
//		int count=0;
//		while(i<=100) {
//			i+=2;
//			count++;
//		}
//		System.out.println(count);
		
//		int i=1;
//		int count=0;
//		while(i<=100) {
//			if(i%3==0) {
//				count++;
//			}
//			i++;
//		}
//		System.out.println(count);
		
//		int i=1;
//		int count=0;
//		while(i<=100) {
//			if(i%2==0 && i%5==0) {
//				count++;
//			}
//			i++;
//		}
//System.out.println(count);
//		int i=1;
//		int count=0;
//		while(i<=100) {
//			if(i%4==0 && i%8!=0) {
//				count++;
//			}
//			i++;
//		}
//System.out.println(count);
	
//		int i=1;
//		int n=7;
//		while(i<=10) {
//			System.out.println(n+ "*" + i +"=" +(n*i));
//			i++;
//		}
//		
//		int i=10;
//		int n=7;
//		while(i>=1) {
//			System.out.println(n+ "*" + i +"=" +(n*i));
//			i--;
//		}
		
		
//		for(int i=1;i<=4;i++) {
//			for(int j=1;j<=4;j++) {
//				System.out.print("* ");
//			}
//		System.out.println();
//		}
//		int n=5;
//		for(int i=1;i<=n;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print("* ");
//				
//			}
//			System.out.println();
//		}
		
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n+1-i;j++) {
				System.out.print("* ");
				
			}
			System.out.println();
		}
		
 }
}