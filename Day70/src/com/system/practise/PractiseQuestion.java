package com.system.practise;

import java.util.Arrays;
import java.util.List;

public class PractiseQuestion {

	public static void main(String args[]) 
	{
		List<Integer> salaries = Arrays.asList(4500050, 5200000, 6150075, 4800000, 7500025);
		
		salaries.stream()
		.distinct() // remove duplicate
		.sorted((a,b) -> a.compareTo(b)) // sorting
		.skip(1) // skipping n
		.limit(1) // a
		.forEach( p-> System.out.println(p)); 
	}
	
}
