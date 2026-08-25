package com.Memorymanagement;

public class MemoryManagementPractice {
	int orgId = 245233;
	String orgName="Sushma tutorials";
	String ceo="Shiva reddy";
	int noofdept=2;
	static double networth=500.00;

	public static void main(String[] args) throws Exception {
		int empId=456;
		String empName="Nirvik";
		double salary=450.00;
		
		MemoryManagementPractice e1 = new MemoryManagementPractice();
		e1.getOrdId();
		System.out.println(MemoryManagementPractice.getNetworth());
		
		
		
		MemoryManagementPractice e11 = new MemoryManagementPractice();
		e11.deleteEmployee(101);
		
		Thread.sleep(5000);
	}
		
		public int getOrdId() {
			return orgId;
		}
		
		public void deleteEmployee(int empId) {
			//code
		}
		
		public static double getNetworth() {
			return networth;
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	

}	
		//What is memory management
		//To perform any action we need some memory
        //2 types  1.ROM(permenant storage)   2.RAM
		//int i = 10;
		//10 is stored in i and i is stored in memory
		//java lo class create chesinappudu..aa class lo unnna members annitiki memory anedi ela allocate chestamu anedi..memory management
		
		
		//different memory areas  or runtime data areas  
		//1.stack area  2 metaspace(ermGen)  3 heap area
		
		
		//native area....the memory which is allocated to java called native area
		
		//heap area 
		//objects  and string literals ni store cheyadaniki heap area ni use chestam
		//objects ni direct ga heap area lo store chestamu..but string literals ni string pool lo store chetsmu(heap area lone oka comartment)
		//arrays 
		//instance variables and methods
		
		
		//stack area
		//local and reference varaibles ni store chestam
		//Stack area lo direct ga local and reference variables store avvuvu...avi store avvadaniki stacks craete avthai





//meta space
//class structure
//static methods
//static varaibles
//static blocks



//now will learn how the program will execute and use thismemory 
//program ni execution cheste ..internal g aoka thread create avthundhi
//prati program kuda java lo oka thread meda execution jaruguthundhi
//how we know that thread is there or not...usin Thread.sleep(30000)


//Java Interview question..
//---------------------------------
//min java program run cheyadaniki oka thread untadi
//deafult memory of heap  is 768MB and stack is 1MB
//performance of stack is high and heap is low ..becoz heap has so many objects ..so computation is difficult

//(referTestMemory.java)
//stack full aithe stack overflow exception vastundhiS(java.lang.StackOverflowError)
//ala rakunda undali ante stack area memory increase cheyali..adi ela cheyalia ante
//run..run as configurations..arguments..VM arguments  .. -Xss2m


//heap memory full aithe  java.lang.OutOfMemoryError: Java heap space
//-Xmx5000m






//for every thread one stack is created
//ee stack lo stack frames untai
//prati stack frame lo oka method ki sambandichina data untadi

//for example..main method
//andulo local variables and e1 is reference varaibles

//ee stack frmaes lo..main method lo unna variables ki oka stack frame..objects ki oka stack frame ..methods ki okati
//= operator unte adi key value pair laga untadi
//ee stack frmae lo mundu primitive variable store avthai

//empName ..string kad adi ekkada kakunda mundu string pool lo store avthundi...but empName address stack area lo unatdi
//e1 kuda object kada adi kuda heap area lo store avthundi...dani address stack area lo store avthundhi
//ee e1 object lo ..instance variables and methods unati

//e2 kuda object ..same as above

//stack varaible..metaspace lo store avthundhi
//meta space lo method area unatdi
//method area lo enni classes  aa class ki sambancdichina  anni stati blocks ,staic methods ,static variable cretae avthai 
//and RUNTIME CONSTANT POOL kuda create avthiundji

//Constant pool lo symbolic representation untai..means #13 ala unte ..avi replacement ayyi class structure RUN TIME cONASTANT POOL LO untundhi



//but Metaspace ki memory fixed ga undadu

















		
		
		

