package com.lambdaexpressions;

public class LambdaPractice {

	public static void main(String[] args) {
		/*
		 * Lambda expression means ..short forms lo cheppadam..rewriting the code..reducing the no of lines of code
		 * 
		 * lambada expression are used to implement only Functional Interfaces...
		 */
		
		
		
		
		A a = new A();
		a.drive();
		
		
		
		B b = new B();
		b.drive(30);
		
		C c = new C();
		c.drive(70, "tata");
		
		
		D d = new D();
		d.getSpeed();
		System.out.println(d.getSpeed());
		
		//ananymous class use chesam interfcae ni implemnet kosam
		car c1= new car() {

			@Override
			public void drive() {
				System.out.println("Anonymous ni use chesam");
				
			}
			
		};
		
		c1.drive();
		
		
		
		
		
		car1 c3= new car1() {


			@Override
			public void drive(int speed) {
				// TODO Auto-generated method stub
				
			}
			
		};
		
		c3.drive(70);
		
		
		
		
		car2 c5= new car2() {



			@Override
			public void drive(int speed, String name) {
				
				System.out.println("using anonymous 2 parameyerd");
			}
			
		};
		
		c5.drive(70, "baleno");
		
		
		
		car3 c6= new car3() {

			@Override
			public int getSpeed() {
				// TODO Auto-generated method stub
				return 890;
			}
			
		};
	c6.getSpeed();
	System.out.println(c6.getSpeed());
		
		
		//lambda expression use chesi functional interface ni implement chestunnam
		car c2= () -> { 
			int speed =50;
			System.out.println("lambda ni use chesam");
			
			System.out.println("Drive car slowly at speed" +" "+ speed);
			
			if(speed>100)
				System.out.println("drive fast");
			else
				System.out.println("drive slow");
		};
				c2.drive();

//		car c2= () -> System.out.println("lambda ni use chesam");
//		c2.drive();
				
				
				
				//if interface has any parameter
				
				car1 c4= (speed) -> { 
					//int speed1 =50;
					System.out.println("lambda ni use chesam");
					
					System.out.println("Drive car slowly at speed" +" "+ speed);
					
					if(speed>100)
						System.out.println("drive fast");
					else
						System.out.println("drive slow");
				};
						c4.drive(600);
						
						
						
						
						
					//if interface having multiple parameters	
						car2 c61= (speed,name) -> { 
							//int speed1 =50;
							System.out.println("lambda ni use chesam");
							
							System.out.println("Drive car slowly at speed" +" "+ speed);
							
							if(speed>100)
								System.out.println("drive fast");
							else
								System.out.println("drive slow");
						};
								c61.drive(600, "audi");
								
								
								
								
								
								
								car3 c611= () -> { 
									int speed =50;
									
									System.out.println("lambda ni use chesam");
									
									System.out.println("Drive car slowly at speed" +" "+ speed);
									
									if(speed>100)
										System.out.println("drive fast");
									else
										System.out.println("drive slow");
									return 500;
									
								};
										c611.getSpeed();
										System.out.println(c611.getSpeed());

	}

}
//normal class create chesi interface ni implement chesam
class A implements  car{

	@Override
	public void drive() {
		System.out.println("Drive method");
		
	}
	
}



//intertface having parameter
class B implements  car1{

	@Override
	public void drive(int s) {
		System.out.println("Drive ...method");
		
	}
	
}


class C implements car2{

	@Override
	public void drive(int speed, String name) {
		System.out.println("two parametrs");
		
	}
	
}


class D implements car3{

	@Override
	public int getSpeed() {
		// TODO Auto-generated method stub
		return 40;
	}
	
}





@FunctionalInterface
interface car{
	public void drive();
}

//if this interface pass any argument
@FunctionalInterface
interface car1{
	public void drive(int speed);
}



@FunctionalInterface
interface car2{
	public void drive(int speed,String name);
}



@FunctionalInterface
interface car3{
	public int getSpeed();
}












