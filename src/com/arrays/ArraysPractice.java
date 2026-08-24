package com.arrays;

class Company{
	int empid;
	double salary;
}
public class ArraysPractice {

	public static void main(String[] args) {
//		int k[]=new int[9];
//		
//		for(int i=0;i<k.length;i++) {
//			 k[i]= (int)(Math.random()*100)+1;
//			 System.out.print(k[i]+" ");
			 
			 
			 
			 Company company[]=new Company[3];
			 
			 company[0]=new Company();
			 company[1]=new Company();
			 company[2]=new Company();
			 
			 company[0].empid=375;
			 company[0].salary=456421.9;
			 
			 company[1].empid=379;
			 company[1].salary=4556745.9;
			 
			 company[2].empid=365;
			 company[2].salary=23456.9;
			 
			 
			 for(int i1=0;i1<company.length;i1++) {
				 System.out.println(company[i1].empid +"  "+ company[i1].salary);
			 }
		} ///edi math.random function use chesa...manam values ivvaka poina ave teskuntai +1 add cheste 1 to 100 lekunte 0-99
		/*
		 * 0 to n-1:

(int)(Math.random() * n)

1 to n:

(int)(Math.random() * n) + 1


👉 0.0 nunchi 1.0 less than random decimal istundi.

Example:

0.23
0.87
0.45
0.91

* 100 chesthe:

23.0
87.0
45.0
91.0

(int) petti decimal remove chestham:

23
87
45
91

So 0–99 madhya random integers vastayi.
		 */
		
//		int arr[] =new int[5];
//		int arr1[]= {1,2,3,4,5};
//		int arr2[]= new int[] {1,2,3,5,7};
//		
//		int arr3[];
//		arr3=new int[] {1,2,3,4,5,6};
//		arr[0]=9;
//		arr[1]=8;
//		arr[2]=7;
//		arr[3]=34;
//		arr[4]=45;
//		arr[1]=67;
//		arr[1]=89;
//		int sum=0;
////		for(int i=0;i<arr.length;i++) {
////			System.out.println(arr[i]);
////			
////			sum=sum+arr[i];
////			
////		}
////		System.out.println(sum);
//		int i = 0;
//		while(i<arr.length) {
//			System.out.println(arr[i]);
//			sum=sum+arr[i];
//			i++;
//			
//		}
//		System.out.println(sum);
	}

//}


/*
 *Array kuda oka container like variable kani variable lo oka values ni matrame stre chestamu but array n no of values ni store cheyachu
 *Reassignment is possible inarrays
 *array is a object ante new keyword tho rastunnam kada anduke adi object ani antam and heap memory lo store avthudbhi
 *Arrays have a fixed size, store elements of a specific type, and insertion/deletion can require shifting elements. Also, arrays provide fewer built-in operations compared with collection classes like ArrayList
 * 
 */
