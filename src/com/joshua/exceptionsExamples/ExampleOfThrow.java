package com.joshua.exceptionsExamples;

public class ExampleOfThrow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Password obj= new Password();
		try {
			obj.checkPasswordLength(7);
		} catch(Exception e) {
			System.out.println("Printing Exception "+e.getMessage());
		}
			
	}

}
