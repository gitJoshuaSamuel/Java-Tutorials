package com.joshua.abstractclasses;

public class FullTime extends Employee{
	int Salary;
	FullTime(String name, int id, int Salary){
		super(name, id);
		this.Salary=Salary;
	}

	@Override
	public int calculateSalary() {
		// TODO Auto-generated method stub
		return Salary;
	}
}
