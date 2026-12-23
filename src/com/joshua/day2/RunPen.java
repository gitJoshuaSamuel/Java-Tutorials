package com.joshua.day2;

public class RunPen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pen joshuaPen= new Pen();
		joshuaPen.color="Orange";
//		joshuaPen.ink=40;
		joshuaPen.isWriting();
		
		Pen joshuaPen2= new Pen();
		joshuaPen2.color="Pink";
//		joshuaPen2.ink=50;
		joshuaPen2.isWriting();
		
		int c =joshuaPen.printmessage(10, 20);
		System.out.println("The output is: "+c);
	}

}
