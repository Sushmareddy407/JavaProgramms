package com.instancevariables;

public class Light {
/*
 * Instance Variable
boolean isLightOn = false;
Methods
switchOn();       // Set isLightOn = true
switchOff();      // Set isLightOn = false
displayStatus();  // Print "Light is ON" or "Light is OFF"
In main()
Create one Light object.
Display the initial status.
Switch the light ON.
Display the status.
Switch the light OFF.
Display the status.
 */
	boolean isLightOn=false;
	
	void switchOn() {
		isLightOn=true;
	}
	
	void switchOff() {
		isLightOn=false;
	}
	
	void displayStatus() {
		if(isLightOn==true) {
			System.out.println("Light ON");
		}else {
			System.out.println("Light OFF");
		}
	}
	public static void main(String[] args) {
		Light l=new Light();
		l.displayStatus();
		l.switchOn();
		l.displayStatus();
		l.switchOff();
		l.displayStatus();
	}

}
