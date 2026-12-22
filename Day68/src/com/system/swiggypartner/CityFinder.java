package com.system.swiggypartner;

import java.util.List;
import java.util.stream.Collectors;

public class CityFinder {

	public static void main(String args[]) {

		CityFinderRepository cityRepo = new CityFinderRepository();
		List<String> cityList = cityRepo.viewAllCities();

		List<String> cities = cityList.stream()
				.map(c -> c.toLowerCase())
				.filter(m -> m.startsWith("m"))
				.collect(Collectors.toList());

		System.out.println("First List with m names: " + cities);

		System.out.print("Greater Than seven: ");
		cityList.stream()
		.filter(l -> l.length() > 7)
		.forEach(System.out::println);
	}

}

/*
 * In Comments: Explain the core difference between map() and filter() regarding
 * transformation vs. condition and input vs. output size.
 * 
 * map() -> map will transform the list without changing the size 
 * filter() -> filter will transform the list with some filters that changes the size
 * filter will change the size based on the condition or operations
 */
