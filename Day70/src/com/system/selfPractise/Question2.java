package com.system.selfPractise;

import java.util.*;
import java.util.stream.Collectors;
public class Question2 {

	/*
	 * Given a List<List<Integer>> containing nested number lists with duplicate
	 * values, flatten it into a single stream, remove duplicates, keep only the
	 * even numbers, sort them in descending order, and collect the result into a
	 * new List.
	 */
	public static void main(String args[]) 
	{
		List<List<Integer>> listNumber = Arrays.asList(Arrays.asList(9,8,7,6),Arrays.asList(2,32,4,64,3),Arrays.asList(9,84,64,3));
		
		
		List<Integer> filteredListNumber = listNumber.stream()
		.flatMap( l -> l.stream() )
		.distinct()
		.filter( remove -> remove%2 == 0 )
		.sorted( (a,b) -> b.compareTo(a))
		.collect(Collectors.toList());
		System.out.println("Filtered List: "+ filteredListNumber);
	}

}
