package com.instancevariables;

public class Fan {
	boolean isOn = false;
	
	void turnOn() {
		  isOn = true;
	}
	
	void turnOff() {
		 isOn = false;
	}
	
	void displayStatus(){
	 if(isOn==true) {
		 System.out.println("Fan is ON");
			 
		 
	 }else {
		 System.out.println("Fan is OFF");
	 }
	}
	public static void main(String[] args) {
		Fan f =new Fan();
		
		
		f.displayStatus();
		 f.turnOn();
		f.displayStatus();
		f. turnOff();
		f.displayStatus();

	}

}
