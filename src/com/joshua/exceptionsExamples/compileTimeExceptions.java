package com.joshua.exceptionsExamples;

public class compileTimeExceptions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        int n = 10;
		        int m = 0;
		        try{
		            int ans = n / m;
		            System.out.println("Answer: " + ans);
		        } catch (ArithmeticException e){
		            System.out.println("Error: Division by zero!");
		        }
		        finally {
		        	System.out.println("The finally block is executed");
		        }
		        System.out.println("Program continues...");
		    }
	

}
