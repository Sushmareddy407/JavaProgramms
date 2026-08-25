package com.anonymousobject;

public class AnonymousObjectPractice {
	String name ="Lakshi";
	
	public void greet() {
		System.out.println("hi" +" "+  name);
	}

	public static void main(String[] args) {
		//geeks for geeks link
		//https://www.geeksforgeeks.org/java/?source=google&medium=cpc&device=c&keyword=
		//java%20tutorial&matchtype=b&campaignid=22125753062&adgroup=180370608889&gad_source=1&gclid=
		//CjwKCAjwktO_BhBrEiwAV70jXsCjm9q7-WKRxNxdS_na2QrYf-Afr-XyBiZGWiDU5Vv3HFzPBcoKpxoCfPYQAvD_BwE
		
		
		
		
		
//		AnonymousObjectPractice aop = new AnonymousObjectPractice();
//		aop.greet();
		
		//edina oka object ni multiple operations ni perform cheyadaniki danni reference cheyali..means 
		//AnonymousObjectPractice aop = new AnonymousObjectPractice(); ela create cheyali
		
		//multiple operations levu annappudu  Anonymous objects ga cretae chetse chalu
		//new AnonymousObjectPractice() ;
		
		
		new AnonymousObjectPractice().greet();
		
		
		//interview question
		//what is anonymous object
		//object ni create chesi ..em variable lo store cheyakunda undali
	 //advantage..code readability,no of lines reduced,garbage collection
		//disadvantage..you cant perform more operations 
		}

}
