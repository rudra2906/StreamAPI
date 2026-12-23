package com.system.practisequestion;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Question3 {

	/*
	 * Min & Max on Filtered Numbers
	 * 
	 * Given a List<Integer>, 
	 * filter only odd numbers and find both the smallest
	 * value (min()) and largest value (max()) using a comparator. 
	 * Handle the empty case cleanly with orElse() (or orElseThrow()).
	 */
	public static void main(String args[]) {

		List<Integer> list = Arrays.asList(9,8,7,6,5,4,13,12,19,3,12,1);
		Stream<Integer>listStream = list.stream()
		.filter(o-> o%2 != 0);
	
		Stream<Integer>listStream2 = list.stream()
				.filter(o-> o%2 != 0);
		Optional<Integer> maximum = listStream.max((a,b)-> a.compareTo(b) );
		Optional<Integer> minimum = listStream2.min((a,b)-> a.compareTo(b) );
		
		System.out.println("Largest: "+ maximum);
		System.out.println("Smallest: "+ minimum);
		
	}

}
