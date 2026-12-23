package com.joshua.day2;

public class Pen {
	
	public String color;
	private int ink;
	public boolean writing=true;
	
	public void isWriting() {
		System.out.println("The Pen color is " +color);
		writing=true;
		System.out.println("The ink value is now reduced to "+ink);
	}
	
	public void notWriting() {
		System.out.println("The Pen is not writing");
		writing=false;
	}
	
	public int printmessage(int a, int b) {
		int c = a+b;
		return c;
	}
	
	
}
