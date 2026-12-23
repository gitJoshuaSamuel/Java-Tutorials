package com.joshua.abstractclasses;

public abstract class Employee {
	protected String name;
	protected int id;
	
	public Employee(String name, int id) {
		this.name=name; // this.name is the instance variable, name is the parameter
		this.id=id;
	}
	
	public void displayDetails() {
		System.out.println("The details are Name: "+this.name+"The id is:"+this.id);		
	}
	
	public abstract int calculateSalary();
}
