package com.typeconversions;

public class TypeconversionPractice {

	public static void main(String[] args) {
		byte b=10;
		short s=20;
		int i=40;
		long l=350;
		float f=34f;
		double d=34.0;
		char c ='a';
		boolean bo =true;
		
		
		
		
		
		byte cb=10;
		int dc=c;
		
		int a = 20;
		byte bd= (byte)a;
		
		
		
		
		
		 int i1=300;
		  //eppudu nenu byte lo insert cheyali ani anukunaa
		  byte bs=(byte) i1;//it doesnot throw any error..kani edi error throw cheyali endukante byte range -128 to 127(256)..indulo manam
		  //300 data ni insert chestunnam..
		  //but edi 44 ni print chestundhi 
		  //0,1,2,3,.........127.......-128,-127,-126.....0.....1,2,3,4, continue
		  
		  
		  
		 // byte b=b+b;//gives error byte ni byte add chestunnam aina error vastundhi....thios is called ""automatic type promption""
//short s1=s+s;//same as above
//byte,short and char meda elanti operations ni perform chesina avi integer ga convert chestundhi
		  
		  //int b1=b+d;//integer kanna takkuva means byte,short,char vi integer ki convert avtahi....
		  //integer kanna ekkva unte avi edi pedda di unte daniki convert chestundhi ..above lo double ki
		  
		//Interview question
		  
		  System.out.println('a'+'a');//194
		  //two char operations cheste adi int ki convert chestundhi...a ascii code +a asciicode
		  
		  
		  System.out.println('A'+5+87956243);
		  System.out.println('A'/'B'+5675457*546);
		  
	}
/*
 * Converting from type to another is type conversion or type casting
 * eg:int to long
 * why do we need it?...by default java will not do all the type conversions
 * 2 types 
 * implicit-automatic -widening-upcasting
 * explicit-manual-narrowing-downcasting
 * 
 * primitive datatypes ni convert cheste type conversion
 * classes,interfaces,objects or non primitives ni convert cheste adi type casting
 * 
 * 
 * 
 * limitations
 * ---------------
 * int i1=300;
 * eppudu nenu byte lo insert cheyali ani anukunaa
 * byte b=i1;
 * 
 * boolean ni ekkada convert cheyalemu
 * 
 * 
 * 
 * 
 * 
 * 
 */
}
