package com.joshua.inheritance;

public class executionFileMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		exampleChildClass joshua=new exampleChildClass(); //object of Child class
		joshua.skillsWeAreGoodAt();//From parent class
		joshua.myhobbies(); //declared in child class
		
		exampleParentClass jacob=new exampleParentClass(); //object of parent class
		jacob.skillsWeAreGoodAt(); // declared in parent class
		
	}

}
