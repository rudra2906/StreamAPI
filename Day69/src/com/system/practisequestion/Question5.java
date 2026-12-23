package com.system.practisequestion;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Question5 {

	public static void main(String args[]) {
		/*
		 * Sort Descending + First Match (findFirst)
		 * 
		 * Given a List<Integer>, sort in descending order with
		 * sorted(Comparator.reverseOrder()), skip the highest element with skip(1), and
		 * retrieve the second-highest number using findFirst() with orElse().
		 */
		
		List<Integer> list = Arrays.asList(9,8,7,6,5,4,13,12,19,3,12,1);
		int result = list.stream()
		.sorted(Comparator.reverseOrder())
		.skip(1)
		.findFirst()
		.orElse(-1);
		
		System.out.println(result);
	}

}
