package com.joshua.interfaces;

public class Drone implements Flight {

	@Override
	public String takeoff() {
		// TODO Auto-generated method stub
		return "The Drone has taken off";
	}

	@Override
	public String touchdown() {
		// TODO Auto-generated method stub
		return "The Drone has touched down";
	}

}
