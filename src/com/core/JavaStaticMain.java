package com.core;

public class JavaStaticMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		JavaStatic Parent= new JavaStatic();
//		Parent.display();
//		
//		JavaStatic1 j1Child= new JavaStatic1();
//		
//		j1Child.display();
//		JavaStatic2 j2Child= new JavaStatic2();
//		j2Child.display();
//		
		System.out.println("=======================================");
		
		
		
		JavaStatic Parent1= new JavaStatic();
		Parent1.display();
		Parent1.setName("Changed In Parent Class Printing from Parent1");
		Parent1.display();
		
		
		
		JavaStatic1 j1Parent= new JavaStatic1();
		
		
		
		
		j1Parent.display();
		JavaStatic2 j2Parent= new JavaStatic2();
		j2Parent.display();
		
		
		
		
		j2Parent.setName("Changeing Name from j2Parent");
		
		
		System.out.println("=====Calling from Parent Dsiplay=================================");
		Parent1.display();
		
		
		

	}

}
