package com.system.practisequestion;

import java.util.Arrays;
import java.util.List;

public class Question4 {

	/*
	 * Filter + Transform + Sum (mapToInt)
	 * 
	 * Given a List<Integer>, filter even numbers, multiply each by 5 with map(),
	 * convert to a primitive IntStream using mapToInt(), and calculate the total
	 * using sum().
	 */
	
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(9,8,7,6,5,4,13,12,19,3,12,1);
		int sum =list.stream()
		.filter(p -> p%2 == 0)
		.map(m-> m*5)
		.mapToInt(Integer::intValue)
		.sum();
		
		System.out.println(sum);
		
	}

}
