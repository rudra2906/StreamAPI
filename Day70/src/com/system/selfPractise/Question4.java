package com.system.selfPractise;

import java.util.*;
public class Question4 {

	/*
	 * Given a List<Integer> of scores with duplicate values, find and print the
	 * third lowest unique score.
	 */
	
	public static void main(String args[]) 
	{
		List<Integer> scores = Arrays.asList(9,7,6,8,5,4,7,4,3,5,5,6);
		
		scores.stream()
		.distinct()
		.sorted((a,b)-> a.compareTo(b))
		.skip(2)
		.limit(1)
		.forEach( print -> System.out.println(print));
		
	}
}
