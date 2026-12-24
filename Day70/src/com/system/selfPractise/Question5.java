package com.system.selfPractise;

import java.util.*;
import java.util.stream.Collectors;
public class Question5 {

	/*
	 * Given a List<List<String>> of nested word lists with duplicates, flatten it,
	 * remove duplicates, convert every word to uppercase, sort them alphabetically,
	 * limit the result to the first 3 words, and collect them into a new List.
	 */
	public static void main(String args[]) 
	{
		List<List<String>> cityList = Arrays.asList( Arrays.asList("Banglore", "mumbai"),Arrays.asList( "jaipur", "Kota","mumbai"), Arrays.asList("jaipur","Bhopal", "indore"));
		
		List<String>filterCityList = cityList.stream()
		.flatMap(list -> list.stream())
		.map(l -> l.toUpperCase())
		.distinct()
		.sorted((a,b)-> a.compareTo(b))
		.limit(3)
		.collect(Collectors.toList());
		
		System.out.println(filterCityList);
	}
	
}
