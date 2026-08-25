package com.patterns;

public class Patternspractice {

	public static void main(String[] args) {

//		Patternspractice.Pattern1(5);
//		Patternspractice.Pattern2(5);
//		Patternspractice.Pattern3(5);
//		Patternspractice.Pattern4(5);
//		Patternspractice.Pattern5(5);
//		Patternspractice.Pattern6(5);
		//Patternspractice.Pattern7(5);
//		Patternspractice.Pattern8(5);
//		Patternspractice.Pattern9(5);
//		Patternspractice.Pattern10(5);
//		Patternspractice.Pattern11(5);
		// Patternspractice.Pattern12(5);
//		Patternspractice.Pattern13(5);
		// Patternspractice.Pattern14(5);
		// Patternspractice.Pattern15(5);

		// Patternspractice.Pattern16(5);
//		Patternspractice.Pattern17(5);
//		Patternspractice.Pattern18(5);
//		Patternspractice.Pattern19(5);
		//Patternspractice.Pattern20(5);
		//Patternspractice.Pattern21(5);
//		Patternspractice.Pattern22(5);
//		Patternspractice.Pattern23(5);
		
//		Patternspractice.Pattern24(5);
	//	Patternspractice.Pattern25(5);
		//Patternspractice.Pattern26(5);
		//Patternspractice.Pattern26(5);
//		Patternspractice.Pattern27(5);
		
		//Patternspractice.Pattern28(5);
		
		//Patternspractice.Pattern29(5);
		//Patternspractice.Pattern30(5);
		
		//Patternspractice.Pattern31(5);
	//	Patternspractice.Pattern32(5);
		//Patternspractice.Pattern33(5);
		
//		Patternspractice.Pattern34(5);
		
		//Patternspractice.Pattern35(5);
		
//		Patternspractice.Pattern36(5);
//		Patternspractice.Pattern37(5);
//		Patternspractice.Pattern38(5);
//		
//		Patternspractice.Pattern39(5);
		
		
		//Patternspractice.Pattern40(5);
//		Patternspractice.Pattern41(5);
		//Patternspractice.Pattern42(5);
//		Patternspractice.Pattern43(5);
		
//		Patternspractice.Pattern44(5);
		Patternspractice.Pattern45(5);
	}

	static void Pattern1(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	static void Pattern2(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	static void Pattern3(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

	static void Pattern4(int n) {
		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

	static void Pattern5(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j < i; j++) {
				System.out.print("* ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

	static void Pattern6(int n) {
		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j < n; j++) {
				System.out.print("* ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

	static void Pattern7(int n) {
		for (int i = 1; i < n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j < i; j++) {
				System.out.print("* ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j < n; j++) {
				System.out.print("* ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

	static void Pattern8(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = i; j < n; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	static void Pattern9(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j < i; j++) {
				System.out.print(" ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	static void Pattern10(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = i; j < n; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}

			for (int j = 1; j <= (n - i) * 2; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}

			System.out.println();
		}
	}

	static void Pattern11(int n) {
		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for (int i = 1; i <= n; i++) {
			for (int j = i; j < n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	static void Pattern12(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for (int i = 2; i <= n; i++) {

			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

	static void Pattern13(int n) {
		for (int i = 1; i < n; i++) {

			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for (int i = 1; i <= n; i++) {
			for (int j = i; j < n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for (int i = 2; i <= n; i++) {

			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	// increasing right traingle

//	static void Pattern14(int n) {
//		for(int i=1;i<=n;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print(i+" ");
//			}
//			System.out.println();
//		}
//	}
	static void Pattern14(int n) {
		for (int i = 1, p = 1; i <= n; i++, p++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(p + " ");
			}
			System.out.println();
		}
	}

	static void Pattern15(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print(i + " ");
			}
			System.out.println();
		}
	}

	// decresing number

	static void Pattern16(int n) {
		for (int i = 1, p = 5; i <= n; i++, p--) {
			for (int j = 1; j <= i; j++) {
				System.out.print(p + " ");
			}
			System.out.println();
		}
	}

	// 0,2,4
	static void Pattern17(int n) {
		for (int i = 1, p = 0; i <= n; i++, p += 2) {
			for (int j = i; j <= n; j++) {
				System.out.print(p + " ");
			}
			System.out.println();
		}
	}

	// if pattern is 1st and 3 rd same

	static void Pattern18(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				if(i%2==0)
				System.out.print("1");
				else
					System.out.print("2");
			}
			System.out.println();
		}
	}
	
	
	static void Pattern19(int n) {
		int p=1;
		for (int i = 1; i < n; i++,p++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j < i; j++) {
				System.out.print(p+" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(p+" ");
			}
			System.out.println();
		}

		for (int i = 1; i <= n; i++,p++) {

			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j < n; j++) {
				System.out.print(p+" ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print(p+" ");
			}
			System.out.println();
		}

	}

	
	
	
	
	
	
	
	static void Pattern20(int n) {
		for (int i = 1,p=1; i < n; i++,p++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j < i; j++) {
				System.out.print(p+" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(p+" ");
			}
			System.out.println();
		}

		for (int i = 1,p=5; i <= n; i++,p--) {

			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j < n; j++) {
				System.out.print(p+" ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print(p+" ");
			}
			System.out.println();
		}

	}


//change in column
	
	static void Pattern21(int n) {
		for (int i = 1; i <= n; i++) {
			int p=1;
			for (int j = 1; j <= i; j++) {
				System.out.print(p++ +" ");
			}
			System.out.println();
		}
	}
	
	static void Pattern22(int n) {
		for (int i = 1; i <= n; i++) {
			int p=1;
			for (int j = i; j <= n; j++) {
				System.out.print(p++ +" ");
			}
			System.out.println();
		}
	}
	
	static void Pattern23(int n) {
		for (int i = 1; i <= n; i++) {
			int p=1;
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(p++ +" ");
			}
			System.out.println();
		}

	}
	
	static void Pattern24(int n) {
		int p=1;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(p++ +" ");
			}
			System.out.println();
		}
	}
	
	
	static void Pattern25(int n) {
		for (int i = 1; i <= n; i++) {
			int p=1;
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j < i; j++) {
				System.out.print(p++ +" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(p-- +" ");
			}
			System.out.println();
		}

	}

	
	
	static void Pattern26(int n) {
		for (int i = 1; i <= n; i++) {
			int p=5;
			for (int j = 1; j <= i; j++) {
				System.out.print(p-- +" ");
			}
			System.out.println();
		}
	}

	
	
	static void Pattern27(int n) {
		for (int i = 1; i <= n; i++) {
			int p=5;
			for (int j = i; j <= n; j++) {
				System.out.print(p-- +" ");
			}
			System.out.println();
		}
	}
	
	
	
	
	static void Pattern28(int n) {
		for (int i = 1, p='A';i <= n; i++,p++) {
			for (int j = 1; j <= i; j++) {
				System.out.print((char)p+" ");
			}
			System.out.println();
		}
	}
	
	
	static void Pattern29(int n) {
		for (int i = 1,p='A'; i <= n; i++,p++) {
			for (int j = 1; j <= i; j++) {
				System.out.print((char)p+" ");
			}
			System.out.println();
		}
	}
	
	static void Pattern30(int n) {
		for (int i = 1,p='E'; i <= n; i++,p--) {
			for (int j = 1; j <= i; j++) {
				System.out.print((char)p+" ");
			}
			System.out.println();
		}
	}
	
	static void Pattern31(int n) {
		for (int i = 1,p='A'; i <= n; i++,p+=2) {
			for (int j = 1; j <= i; j++) {
				System.out.print((char)p+" ");
			}
			System.out.println();
		}
	}

	
	
	
	
	
	static void Pattern32(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				if(i%2==0)
				System.out.print("A");
				else
					System.out.print("B");
			}
			System.out.println();
		}
	}
	
	
	static void Pattern33(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				if(i%2==0)
				System.out.print("0");
				else
					System.out.print("Z");
			}
			System.out.println();
		}
	}

	
	
	
	static void Pattern34(int n) {
		int p='A';
		for (int i = 1; i < n; i++,p++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j < i; j++) {
				System.out.print((char)p+" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print((char)p+" ");
			}
			System.out.println();
		}

		for (int i = 1; i <= n; i++,p++) {

			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j < n; j++) {
				System.out.print((char)p+" ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print((char)p+" ");
			}
			System.out.println();
		}

	}

	
	
	
	static void Pattern35(int n) {
		for (int i = 1,p='A'; i < n; i++,p++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j < i; j++) {
				System.out.print((char)p+" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print((char)p+" ");
			}
			System.out.println();
		}

		for (int i = 1,p='E'; i <= n; i++,p--) {

			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j < n; j++) {
				System.out.print((char)p+" ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print((char)p+" ");
			}
			System.out.println();
		}

	}
	
	static void Pattern36(int n) {
		for (int i = 1,p='A'; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print((char)p++ +" ");
			}
			System.out.println();
		}
	}
	
	
	static void Pattern37(int n) {
		for (int i = 1; i <= n; i++) {
			int p='A';
			for (int j = 1; j <= i; j++) {
				System.out.print((char)p++ +" ");
			}
			System.out.println();
		}
	}
	
	

	static void Pattern38(int n) {
		for (int i = 1; i <= n; i++) {
int p='A';
			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print((char)p++ +" ");
			}
			System.out.println();
		}

	}
	
	static void Pattern39(int n) {
		for (int i = 1; i <= n; i++) {
			int p='E';
			for (int j = 1; j <= i; j++) {
				System.out.print((char)p-- +" ");
			}
			System.out.println();
		}
	}
	
	static void Pattern40(int n) {
		for (int i = 1,k='E'; i <= n; i++,k--) {
int p=k;
			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print((char)p-- +" ");
			}
			System.out.println();
		}

	}
	
	
	
	
	static void Pattern41(int n) {
		String s="CODER";
		int a=s.length();
		for (int i = 1,p=0; i <= a; i++,p++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(s.charAt(p) +" ");
			}
			System.out.println();
		}
	}
	
	static void Pattern42(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(j==1||j==n)
				System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println("  ");
		}
	}
	
	
	
	static void Pattern43(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==n/2+1||j==n/2+1)
				System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println("  ");
		}
	}

	
	
	static void Pattern44(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==j||i+j==n+1)
				System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println("  ");
		}
	}

	
	
	static void Pattern45(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==1||i==n||j==1||j==n)
				System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println("  ");
		}
	}

}