package com.joshua.exceptionsExamples;

public class exampleOfThrows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThrowsPassword obj=new ThrowsPassword();
		String password="12345";
		try {
		if(password == null) {
			obj.PasswordDoesNotExist();
		}
		System.out.println("Password Exists");
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println("Don't have the password as null");
		}
		finally {
			System.out.println("Page gets redirected");
		}
	}

}
