package com.joshua.abstractclasses;

public class InterfaceLogic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee obj=new PartTime("Joshua",1001,10000);
		Employee obj2=new PartTime("Samuel",1002,5000);
		
		System.out.println("The Fulltime salary is "+obj.calculateSalary());
		System.out.println("The Parttime salary is "+obj2.calculateSalary());

	}

}
