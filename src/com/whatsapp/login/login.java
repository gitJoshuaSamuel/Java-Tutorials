package com.whatsapp.login;

public class login {
	//variables
	private String username;
	private String password;
	
	//methods
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		if(username.contains("@")) {
		this.username = username;
		}
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
}
