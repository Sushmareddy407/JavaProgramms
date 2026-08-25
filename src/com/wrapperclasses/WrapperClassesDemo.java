package com.wrapperclasses;

import java.util.ArrayList;

public class WrapperClassesDemo {
/*
 * Create a class WrapperClassesDemo.

Inside main():

1. Store the following values as Strings:

empId = "101"
age = "26"
basicSalary = "50000"
bonus = "10000"
tax = "5000"

2. Convert the above Strings into appropriate wrapper/primitive types using parseInt() and valueOf().

3. Calculate:
   Gross Salary = Basic Salary + Bonus
   Net Salary = Gross Salary - Tax
   Print both.

4. Create an ArrayList<Integer> and store:
   10, 20, 30, 40, 50
   (Do not use Integer.valueOf() explicitly.)

5. Retrieve the first element into an int variable and print it.
   (Use automatic Unboxing.)

6. Create:
   Integer a = 100;
   Integer b = 100;
   Integer c = 200;
   Integer d = 200;

   Print:
   a == b
   c == d
   c.equals(d)

7. Print:
   Integer.MAX_VALUE
   Integer.MIN_VALUE

8. Create:
   Integer rating = Integer.valueOf("5");
   int experience = Integer.parseInt("6");
   Print both.

9. Create:
   Integer attendance = 95;
   Convert it into primitive int using Unboxing and print it.

10. Create:
    Integer incentive = null;
    Print it.

11. Finally write:

    String value = "ABC";
    Integer.parseInt(value);

    Answer:
    - Compile Error or Runtime Error?
    - Exception name?
    - Why does it occur?
 */
	public static void main(String[] args) {
		
		String empID="101";
		
		
			String 	 age = "26";
			String	basicSalary = "50000";
			String	bonus = "10000";
			String	tax = "5000";
			
			//2. Convert the above Strings into appropriate wrapper/primitive types using parseInt() and valueOf()
	int empid1=Integer.parseInt(empID);
	int age1=Integer.parseInt(age);
	int basicsalary1=Integer.parseInt(basicSalary);
	int bonus1=Integer.parseInt(bonus);
	int tax1=Integer.parseInt(tax);
	
	String empid2=String.valueOf(empid1);
	String age2=String.valueOf(age1);
	String basicsalary2=String.valueOf(basicsalary1);
	String bonus2=String.valueOf(bonus1);
	String tax2=String.valueOf(tax1);
	
	
	/*
	 * 3. Calculate:
   Gross Salary = Basic Salary + Bonus
   Net Salary = Gross Salary - Tax
   Print both.

	 */
	
	int GrossSalary=basicsalary1+bonus1;
	System.out.println(GrossSalary);
	
	int NetSalary=GrossSalary-tax1;
	System.out.println(NetSalary);
	
	/*
	 * 4. Create an ArrayList<Integer> and store:
   10, 20, 30, 40, 50
   (Do not use Integer.valueOf() explicitly.)
	 */
	
	ArrayList<Integer> li=new ArrayList<>();
	li.add(10);
	li.add(20);
	li.add(30);
	li.add(40);
	li.add(50);
	
	/*
	 * 5. Retrieve the first element into an int variable and print it.
   (Use automatic Unboxing.)

	 */
	
	/*
	 * 6. Create:
   Integer a = 100;
   Integer b = 100;
   Integer c = 200;
   Integer d = 200;

   Print:
   a == b
   c == d
   c.equals(d)
	 */
	   Integer a = 100;
	   Integer b = 100;
	   Integer c = 200;
	   Integer d = 200;
	   System.out.println(a==b);
	   System.out.println(c==d);
	   System.out.println(c.equals(d));
	   System.out.println(Integer.MAX_VALUE);
	   System.out.println(Integer.MIN_VALUE);
	   /*
	    * 8. Create:
   Integer rating = Integer.valueOf("5");
   int experience = Integer.parseInt("6");
   Print both.
	    */
	   Integer rating = Integer.valueOf("5");
	   int experience = Integer.parseInt("6");
	   System.out.println(rating);
	   System.out.println(experience);
	   
	   /*
	    * 9. Create:
   Integer attendance = 95;
   Convert it into primitive int using Unboxing and print it.

	    */
	   Integer attendance = 95;
	   int attendance1=attendance.intValue();
	   System.out.println(attendance1);
	   
	   Integer incentive = null;
	   System.out.println(incentive);
	   
	  // ABC vastundhi
	   
	}

}
