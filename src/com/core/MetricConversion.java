package com.core;

public class MetricConversion {

	public static void main(String[] args) {
		System.out.println(convertToCM(2));
		
		System.out.println("Height: "+ convertToCM(6,0));
	}
	
	public static double convertToCM(double inches) {
		
		return inches * 2.54;
	}
	
	
	public static double convertToCM(int heightInFoot, double remainingHeightInInches) {
		
		
		return convertToCM((double) heightInFoot * 12) + convertToCM(remainingHeightInInches);
	}
	
}
