package com.joshua.exceptionsExamples;

public class Password {
	public void checkPasswordLength(int a){
		if (a<8) {
			throw new IllegalArgumentException("The password is less than 8");
		}
		if(a>8) {
			System.out.println("The password is above 8 char");
		}
	}
}
