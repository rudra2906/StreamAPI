package com.system.selfPractise;

import java.util.*;
import java.util.stream.Collectors;
public class Question1 {

	/*
	 * Given a List<List<String>> of nested city lists, flatten it into a single
	 * List<String>, keep only the city names that start with "B", and collect the
	 * result into a new List.
	 */
	public static void main(String args[]) {

		List<List<String>> cityList = Arrays.asList( Arrays.asList("Banglore", "mumbai"),Arrays.asList( "jaipur", "Kota"), Arrays.asList("Bhopal", "indore"));
		
		List<String>cityListFiltered = cityList.stream()
		.flatMap(f-> f.stream())
		.filter( cityName -> cityName.startsWith("B"))
		.collect(Collectors.toList());
		
		System.out.println(cityListFiltered);
		
	}
}
