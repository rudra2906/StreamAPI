package com.system.practisequestion;

import java.util.Arrays;
import java.util.List;

public class Question9 {

	/*
	 * Given a List<Integer>, skip the first 2 elements, filter numbers strictly
	 * greater than 10, multiply each by 2, and calculate the total using mapToInt()
	 * and sum().
	 */
	
	public static void main(String args[]) 
	{
		List<Integer> list = Arrays.asList(9, 8, 7, 6, 5, 4, 13, 12, 19, 3, 12, 1);
		int sum = list.stream()   // converting collection to stream 
		.skip(2) // intermediate operation , to skip the elements 
		.filter(n-> n>10)           // intermediate operation is executed only when terminate operation is triggered 
		.map(m -> m*2)					// stream is lazy 
		.mapToInt(Integer::intValue)
		.sum(); // terminate operation 
		System.out.println("Sum: "+sum);
	}
}
