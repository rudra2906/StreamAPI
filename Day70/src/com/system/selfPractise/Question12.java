package com.system.selfPractise;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Question12 {

	/*
	 * Splits elements into exactly two buckets (true and false) based on a boolean
	 * predicate, returning a Map<Boolean, List<T>>.
	 */
	
	public static void main(String args[]) 
	{
		List<Integer> scores = Arrays.asList(9,7,6,8,5,4,7,4,3,5,5,6);
		
		Map<Boolean, List<Integer>>map =scores.stream()
		.collect(Collectors.partitioningBy(s-> s%2 ==0));
		
		System.out.println(map);
	}

}
