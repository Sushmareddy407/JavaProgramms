package com.garbagecollection;

public class GarbagePractice {

	
		/*
		 * Garabge collection is the process of removing unused objects ,unreferenced objects and anonymous objects(anonumous is one time use only)
		 * this introduced for efficient memory using and performance improoving kosam ..we have limited memory
		 * How does the garbage collection works...first it will mark the unused objects,unreferenced objects and anonumous objects
		 * next this will sweep those objetcs
		 * 
		 * garbage colelction happens automatically..
		 * 
		 * you can perform garbage collection manually
		 * 
		 * JVM lo execution engine lo garbage collection undi
		 * 
		 * garabge collection will perform o heap and meta space ..but not stack area..becoz in stack area ,it will automatically delets objects 
		 * after use
		 * 
		 * This garbage collection will pause the execution of program..so the performance also decreses..so java introduced GENERATION BASED GARBAGE COLLECTION
		 * 
		 * i.e is young generation ---different spaces...Eden space ,(from space(s0) , to space(s1)(survival spaces))
		 *        old generation
		 *        
		 *        
		 *  whenever we crate objects ..it will come to first to eden space
		 *  when eden space fill aithe..appudu garabge collector vastundhi(this is tool)..adi eden space l unna objects ni MARK chestundhi
		 *  
		 *  MSC...mark,sweep,compact
		 *  
		 *  then sweep chesi..compact chestundhi.
		 *  after this process ..garbage collector moves this remaining objects to eden space to from space(this is minor garabge collection)
		 *  
		 *  Minor garabage collection,Major garabge collection
		 *  
		 *  again malli process chestundhi..malli objects eden space lo unte adi malli mark chesi sweep chesi compact chestundhi
		 *  from space lo unna objects ni kuda same MSC chestundhi
		 *  
		 *  eppdu MSC ayyak...adi objects ni tesukoni velli TOspace lo pedthundhi(adi eppudina kaliga unna space lopettalani chustundhi)
		 *  
		 *  
		 *  15 times...malli process chestundhi...avi unna objects ni old generation ki move chestundhi
		 *  
		 *  means that are some important ani
		 *  old generation lo kuda garabge collection perform chestundhi..but not frequently..becoz it will think these are some important 
		 *  this process is called MAJOR GARBAGE COLLECTION
		 *  
		 *  
		 *  METASPACE lo kuda elane process chestundhi..adi MAJOR GARBAGE COLLECTION 
		 *  
		   
		 *        
		 *        
		 * 
		 */
	public void finalize() {
		System.out.println("finalize method is executed");
	}
	
	
	
	
	public static void main(String[] args) {
//		System.gc();//or
//		Runtime.getRuntime().gc();
		
		//after calling this system.gc method it will invoke the garbage collector..
		//if we want to perform any additional operations in this process.. na we can use finalize method
		
		GarbagePractice gc1=new GarbagePractice();
		GarbagePractice gc2=new GarbagePractice();
		GarbagePractice gc3=new GarbagePractice();
		//whenever we execute this program..finalize method execte avvadu...andukante..garabage colletion jariginappude finalize method execute avthundi
		//ekkada ame unused,unrefrence,anonymous levu
		
		gc1=null;//this is unreferenced object
		//now 1 time finalize method called
		
		gc2=gc3;
		//now 2 times execute avthundhi
		new GarbagePractice();
		//now 3 times
		
		
		System.gc();
		
	}

}
