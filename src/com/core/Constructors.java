package com.core;

public class Constructors {
	
	public String name,creditLimit,email;
	
	public  Constructors() {
		
		this("Mavii","1222","email@11.com");
		System.out.println("Constructor without args");
	}
	
	public Constructors(String name, String creditLimit, String email) {
		System.out.println("Constructor with all args");
		this.name= name;
		this.creditLimit= creditLimit;
		this.email= email;
		System.out.println(name+", "+creditLimit+", "+email);
	}
	
	public Constructors(String name, String email) {
		
		this(name,"1222",email);
		System.out.println("Constructor with only 2 args");
		
	}
	
	
	public String getName() {
		return this.name;
	}
	
	public String getEmail() {
		return this.email;
	}
	
	public String getCreditlimit() {
		return this.creditLimit;
	}
	
	public void setCreditlimit(String creditLimit) {
		 this.creditLimit=creditLimit;
	}
	public void setName(String name) {
		 this.name=name;
	}
	
	
	public static void main(String[] args) {
		 

		
		Constructors c3= new Constructors("C3","C3","C3@gmail.com");
		Constructors c4= new Constructors("C4","C4","C3@gmail.com");
		
		
		Constructors c5= c3;
		Constructors c6=c4;
		
		System.out.println("c3 :"+c3.getName());
		System.out.println("c5 :"+c5.getName());	
		System.out.println("c4 :"+c4.getName());
		System.out.println("c6 :"+c6.getName());
		
		c3.setName("Mavi C3");
		
		c4.setName("Mavi C4");
		
		
		
		System.out.println("Changed Values");
		
		System.out.println("c3 :"+c3.getName());
		System.out.println("c5 :"+c5.getName());
		System.out.println("c4 :"+c4.getName());
		System.out.println("c6 :"+c6.getName());
		
		
		

		
		
	}
	
	
	
	
	
	
	
}

