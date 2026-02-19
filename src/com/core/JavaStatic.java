package com.core;

public class JavaStatic {
	
	static String MyName="Shivam";
	
	public String getName() {
		return MyName;
				
	}
	
	public void setName(String Name) {
		MyName=Name;;
				
	}
	
	public void display() {
		System.out.println(MyName+"Java Parent Static ");
	}
	

}
