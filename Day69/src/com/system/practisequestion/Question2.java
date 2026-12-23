package com.system.practisequestion;

import java.util.Arrays;
import java.util.List;

public class Question2 {

	/*
	 * Remove Duplicates + Count
	 * 
	 * Given a List<Integer> with duplicate values, remove duplicates using
	 * distinct(), filter numbers greater than 10, and find the total count using
	 * count() (stored in a primitive long).
	 */
	public static void main(String args[]) {

		List<Integer> list = Arrays.asList(9,8,7,6,5,4,13,12,19,3,12,1);
		long count = list.stream()
		.distinct()
		.filter(g -> g>10)
		.count();
		
		
		System.out.println("Count of unique value: "+ count);
	}
}
