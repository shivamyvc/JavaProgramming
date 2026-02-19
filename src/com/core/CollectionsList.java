package com.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsList {
	
	public static void main(String[] args) {
		
		String[] items1= {"Oranges","Kiwi","Pienapple","Apple","Banana"};
		
		
		List<String> onlyList= List.of(items1);
		
		System.out.println(onlyList.toString());
		
		System.out.println(onlyList.getClass().getName());
		
		
		List<String> myList1= new ArrayList<>();
		Collections.addAll(myList1,items1);
		
		System.out.println(myList1.toString());
		myList1.reversed();
		
		System.out.println(myList1.reversed().toString());
		
		
		
		
		
		
		
		
	}
	
	
	
	

}
