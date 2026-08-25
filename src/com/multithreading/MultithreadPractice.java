package com.multithreading;

public class MultithreadPractice {

	public static void main(String[] args) throws InterruptedException {
		
//		System.out.println("Checking if there is any default thread..");
//		System.out.println(Thread.currentThread().getName());
//		System.out.println(Thread.currentThread().getId());//ids line ga undavu..1,6,3,6,2,7,9,..
//		System.out.println(Thread.activeCount());
//		System.out.println(Thread.currentThread().getPriority());
		
		
		
//		Thread t1=new Thread();
//		t1.start();
//		System.out.println(t1.currentThread().getName());
//		//System.out.println(Thread.activeCount());//ekkada 2 active threads vastai..okati main di..inkoti thraed class di
//		
//		Thread t2=new Thread();
//		t2.start();
//		Thread t3=new Thread();
//		t3.start();
//		Thread t4=new Thread();
//		t4.start();
//		Thread t5=new Thread();
//		t5.start();
//		
//		System.out.println(Thread.activeCount());//ekkada 4 vastai..endukante..t1 task chesi kill aipoindhi
		
		
		//ekkada run method lo unna logic ni thread execute chstundhi...manam edina oka piece of code ni execute cheyali ante adi run method lo rayali
		//but nenu direct ga run method ni call cheyalenu..start method ni call chetse adi internal ga run ni call chestundhi
		//anduke ekkda manam OOPS concept in follow avvali..Inheritence
	
//		Employee e = new Employee("T1");
//		e.start();
//		
//		Manager m = new Manager("T2");
//		m.start();
//		//this is multithredaing
		
		
		//if employee class implements runnable interface..direct ga threda class create cheyalemu
//		Employee e = new Employee();
//		Thread t1= new Thread(e);
//		t1.start();
//		
//		
//		Manager m= new Manager();
//		Thread t2= new Thread(m);
//		t2.start();
		
		
		//java multithreading 4 types lo chestam
		//okati extends ni use chesi
		//inkoti runnable ni implements chestundhi
		
		//but extends way undi kada  mari enduku implements ante...manam oka class ni matrame extend cheygalamu..but implements use cheste mutiple interface ni implement cheyachu
		//by deafut java 22 2 ways provide chestundhu
		//migata 2 maname petuukunma
		//okati anonymous class...lambda expressions
		
		//using Anonymous class
//		Runnable r1 = new Runnable() {
//
//			@Override
//			public void run() {
//				System.out.println("Employee kosam" +" "+Thread.currentThread().getName()+" "+Thread.currentThread().getId());
//				
//			}
//			
//		};
//		
//		
//		
//		Runnable r2 = new Runnable() {
//
//			@Override
//			public void run() {
//				System.out.println("Manager kosam" +" "+Thread.currentThread().getName()+" "+Thread.currentThread().getId());
//				
//			}
//			
//		};
		
//		Thread t1= new Thread(r1 ,"t1");
//		Thread t2= new Thread(r2,"t2");
//		t1.start();
//		t2.start();
		
		
		
		
		
		//using lambda expressions
		Runnable r =() ->{

			
				for(int i=0;i<=10;i++) {
				System.out.println("Employee kosam" +" "+Thread.currentThread().getName()+" "+Thread.currentThread().getId());
				
			}
			
		};
		
		

		Runnable r3 = () ->{
		
			for(int i=0;i<=20;i++) {
				System.out.println("Manager kosam" +" "+Thread.currentThread().getName()+" "+Thread.currentThread().getId());
				
			}
			
		};
		
		
		Thread t1= new Thread(r ,"t1");
		Thread t2= new Thread(r3,"t2");
		System.out.println(t1.getState());
		
		t1.start();
		System.out.println(t1.getState());
		
		t1.join();//to get the o/p mottam employee print ayyi next manager
		t1.sleep(10000);
		
		System.out.println(t1.getState());
		t2.start();
		System.out.println(t1.getState());
		
		
		
		
		/*Thread life cycle
		 * 0-new
		 *1- Runnable
		 * 2-blocked
		 * 3-waiting(join)
		 * 4-Timed-waiting(specific time/sleep)
		 * 5-Terminated
		 */
	}
	/*
	 * Task:one simple operation or pani
	 * Thread:ee pani cheyadaniki thread vachindhi,threads will run on one application
	 * ee application run ayyedi.processes lo
	 *process..thread  ..tasks...layers
	 *
	 *
	 *Multithreading is used to improve the performance
	 *..becoz it is going to utilize less no of processes
	 *
	 *
	 *How do we implement multithreading in java:
	 *
	 *To execute the Sysout statement in main method ..one thread is created
	 *java ne eee main method lo unna task ni perform cheyali ante oka thread kavali anduke jav internal oka thread ni create chestundhi
	 *ee main method lo unna enththa  pedda piece of code unna only one thread create avthundhi
	 *java.lang   package nunchi Thread class vastundhi
	 *
	 *to create thread we need to create instance of thread
	 *
	 *thread create avthundhi but adi run avvadu..maname run cheyali start method tho
	 *
	 * 
	 */

}


//class Employee extends Thread{
//	public Employee(String tname) {
//		super(tname);
//	}
//	
//	@Override
//	public void run() {
//		System.out.println("hello lakshi" +" "+ Thread.currentThread().getName()+" "+Thread.currentThread().getId());
//	}
//	
//}
//
//
//
//class Manager extends Thread{
//	
//	public Manager(String tname) {
//		super(tname);
//	}
//	@Override
//	public void run() {
//		System.out.println("Hi Nirvik" +" "+ Thread.currentThread().getName()+" "+Thread.currentThread().getId());
//	}
//	
//}

//class Employee implements Runnable{
//
//	
//	@Override
//	public void run() {
//		System.out.println("hello lakshi" +" "+ Thread.currentThread().getName()+" "+Thread.currentThread().getId());
//	}
//	
//}
//
//
//
//class Manager implements Runnable{
//	
//
//	@Override
//	public void run() {
//		System.out.println("Hi Nirvik" +" "+ Thread.currentThread().getName()+" "+Thread.currentThread().getId());
//	}
//	
//}
//









