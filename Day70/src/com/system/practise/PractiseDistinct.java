package com.system.practise;

import java.util.Arrays;
import java.util.List;

public class PractiseDistinct {

	//distinct -> removes the duplicate from collections 
	public static void main(String args[]) 
	{
		List<String> list = Arrays.asList("Rudransh","rudy", "ishit",  "rudy","sinchnan","Rudransh");
		
		list.stream()
		.distinct()
		.forEach(l -> System.out.println(l));
		
		System.out.println("limit()");
		// limit will give till that element will give you first n elements
		list.stream().limit(3).forEach(p-> System.out.println(p));
		
		System.out.println("skip()");
		//skip will give skip from one to n elements
		list.stream().skip(3).forEach(p-> System.out.println(p));
	}
	
}
