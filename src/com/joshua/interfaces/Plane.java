package com.joshua.interfaces;

public class Plane implements Flight {

	@Override
	public String takeoff() {
		// TODO Auto-generated method stub
		return "The plane has taken off";
	}

	@Override
	public String touchdown() {
		// TODO Auto-generated method stub
		return "The plane has touch down";
	}

}
