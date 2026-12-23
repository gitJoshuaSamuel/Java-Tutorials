package com.joshua.abstractclasses;

import java.util.ArrayList;
import java.util.List;

public class PartTime extends Employee {
	int Salary;
	
	public PartTime(String name, int id, int Salary) {
		super(name, id);
		this.Salary=Salary;
		List<String> obj= new ArrayList<String>(); 
	}

	@Override
	public int calculateSalary() {
		// TODO Auto-generated method stub
		return Salary;
	}
	
}
