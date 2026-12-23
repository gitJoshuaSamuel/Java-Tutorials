package com.joshua.polymorphism;
public class examplePolymorphismOverloading {
	public void addition(int a, int b) {
		int c= a+b;
		System.out.println("Addition with a and b is executed,"
				+ " answer is: "+c);

	}
	
	public void sum(int a, int b) {
		int c= a+b;
		System.out.println("sum with a and b is executed,"
				+ " answer is: "+c);

	}
	
	public void addition(int a, int b, int c) {
		int d= a+b+c;
		System.out.println("Addition with a,b,c is executed"
				+ "answer is: "+d);
	}
}
