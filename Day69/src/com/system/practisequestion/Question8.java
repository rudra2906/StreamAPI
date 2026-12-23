package com.system.practisequestion;

import java.util.Arrays;
import java.util.List;

public class Question8 {

	/*
	 * Given a List<String> of words or city names, filter strings whose length is
	 * greater than 4, convert them to lowercase, sort them alphabetically, and
	 * print each one using forEach().
	 */

	public static void main(String[] args) {

		List<String> city = Arrays.asList("Banglore", "Delhi", "Gurugram", "KL", "WB", "Indore", "Pipariya", "Gurugram", "KL");
		city.stream()
		.filter(g -> g.length() > 4)
		.map(l -> l.toLowerCase())
		.sorted((a, b) -> a.compareTo(b))
				.forEach(s -> System.out.println(s));
	
	}
}
