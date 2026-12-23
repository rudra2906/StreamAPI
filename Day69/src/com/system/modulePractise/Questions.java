package com.system.modulePractise;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Questions {

	// question
	// find the second highest number in a list using streams
	public static void main(String args[]) {
		// find the second highest number in a list using streams

		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);
//
//		Optional<Integer> l = list.stream()
//				.sorted((a,b)->b.compareTo(a))
//				.skip(1)
				
				//.sorted().skip(list.size()-2)
				//.collect(Collectors.toList());
//		System.out.println(l);
		
		Optional<Integer>l = list.stream()
		.sorted((a,b) -> b.compareTo(a))
		.skip(1)
		.findFirst();
		
		
		
	}

}
