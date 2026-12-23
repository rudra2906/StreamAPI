package com.system.practisequestion;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Question7 {

	public static void main(String args[]) {
		/*
		 * Given a List<Integer> with duplicate values, remove duplicates, keep only
		 * numbers divisible by 3, sort them in ascending order, and collect the result
		 * into a new List.
		 */

		List<Integer> list = Arrays.asList(9, 8, 7, 6, 5, 4, 13, 12, 19, 3, 12, 1);

		List<Integer> listFiltered = list.stream() // transforming the collection to stream
				.distinct() // removing duplicates
				.filter(n -> n % 3 == 0) // filtering the number divisible by 3 -> these are intermediate operations
				.sorted((a, b) -> a.compareTo(b)) // sorting based on comparison
				.collect(Collectors.toList()); // terminal operation

		System.out.println(listFiltered);
	}
}