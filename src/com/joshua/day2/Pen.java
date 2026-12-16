package com.joshua.day2;

public class Pen {
	
	public String color="blue";
	public int ink=100;
	public boolean writing=true;
	
	public void isWriting() {
		System.out.println("The Pen is writing");
		writing=true;
		this.ink= ink-10;
		System.out.println("The ink value is now reduced to "+ink);
	}
	
	public void notWriting() {
		System.out.println("The Pen is not writing");
		writing=false;
	}
	
	
}
