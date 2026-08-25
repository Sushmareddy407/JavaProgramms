package com.conditionalstatements;

import java.util.Scanner;

public class Practiceifelse {

	public static void main(String[] args) {
//		//print even or odd
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number");
//		
//		int a=sc.nextInt();
//		
//		if(a%2==0) {
//			System.out.println("Even");
//		}else {
//			System.out.println("odd");
//			
//		}
		
//		//print the grading system
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number");
//		
//		int a=sc.nextInt();
//		if(a>85) {
//			System.out.println("first class");
//		}else if(a>70 && a<85) {
//			System.out.println("Second class");
//		}else if(a>35 &&a<70) {
//			System.out.println("Third class");
//			
//		
//		}else if(a==35) {
//			System.out.println("pass");
//		}else {
//			System.out.println("fail");
//		
//	}
		
		//weekdays
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a dayname");
		String dayName=sc.next();
		
		if(dayName.equals("Monday")||dayName.equals("Tuesday")||
				dayName.equals("wednesday")||dayName.equals("Thrusday")||
				dayName.equals("friday")) {
			System.out.println("Uff its a weekday");
				
		}else if(dayName.equals("Saturday")||dayName.equals("Sunday")) {
			System.out.println("yaa its weekend");
		}
			
		sc.close();
	}
/*
 * 1️⃣ What is the difference between if, else if, and else?
if: Executes if condition is true.

else if: Executes if previous if/else if faild and this condition is true.

else: Executes only if all above conditions fail.

2️⃣ Can we use multiple if statements without else?
✅ Yes. Each if is independent.
But if you want only one block to execute, use if-else if.


3️⃣ What happens if you miss the else part?
Nothing wrong. if works independently.
else is optional — it's just for fallback logic.

4️⃣ Can an if condition check multiple conditions?
Yes, using logical operators like &&, ||:


5️⃣ What is nested if?
An if inside another if block.


1️⃣1️⃣ Login System:
java
Copy
Edit
String user = "admin";
String pass = "1234";

if (user.equals("admin") && pass.equals("1234")) {
    System.out.println("Login successful");
} else {
    System.out.println("Invalid credentials");
}


1️⃣3️⃣ What happens if you write if (x = 10) instead of if (x == 10)?
❌ Compile-time error.
Assignment (=) is not allowed in condition.


1️⃣4️⃣ Is it valid to write if (true) or if (false)?
✅ Yes.

if (true) → block always runs

if (false) → block never runs


1️⃣5️⃣ Can we have else without if?
❌ No. else must follow an if.

java
Copy
Edit
else {
    // ❌ Compile error without if
}


✅ 1. Check if number is Even or Odd
Use % operator or bitwise &


2. Check Positive, Negative, or Zero
java
Copy
Edit
if (num > 0) → Positive  
else if (num < 0) → Negative  
else → Zero

✅ 3. Find the Largest among 3 numbers
java
Copy
Edit
if (a > b && a > c)  
else if (b > c)  
else

✅ 4. Check Leap Year
java
Copy
Edit
if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)


. Voting Eligibility (Age ≥ 18)
✅ 6. Grading System
Use marks → 90+ = A, 80-89 = B, etc.



✅ 7. Character is Vowel or Consonant
Check for a, e, i, o, u (both uppercase & lowercase)


 8. Check whether character is Alphabet, Digit, or Special Character
java
Copy
Edit
if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') → Alphabet  
else if (ch >= '0' && ch <= '9') → Digit  
else → Special Character


✅ 9. Triangle Valid or Not
Take 3 angles →

java
Copy
Edit
if (a + b + c == 180) → Valid Triangle  
else → Invalid


 10. Check if a number is divisible by 5 and 11
java
Copy
Edit
if (num % 5 == 0 && num % 11 == 0)






 */
}
