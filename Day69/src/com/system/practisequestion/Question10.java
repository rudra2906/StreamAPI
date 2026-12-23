package com.system.practisequestion;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Question10 {

	/* sort a list of strings by length
	 * */
	public static void main(String args[]) 
	{
		List<String> city = Arrays.asList("Banglore", "Delhi", "Gurugram", "KL", "WB", "Indore", "Pipariya", "Gurugram", "KL");

		city.stream()
		.sorted( Comparator.comparingInt(c -> c.length()))
		.forEach(word -> System.out.println(word));
		
		
		
	}
}
