package com.example.demo.dto;

public class loginrequest {
	  private String emailAddress;
	  private String password;
	  public String getEmailAddress() {
		  return emailAddress;
	  }
	  public void setEmailAddress(String emailAddress) {
		  this.emailAddress = emailAddress;
	  }
	  public String getPassword() {
		  return password;
	  }
	  public void setPassword(String password) {
		  this.password = password;
	  }
	  public loginrequest(String emailAddress, String password) {
		super();
		this.emailAddress = emailAddress;
		this.password = password;
	  }
	  public loginrequest() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  

}
