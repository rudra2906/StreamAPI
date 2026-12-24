package com.system.selfPractise;

import java.util.*;
import java.util.stream.Collectors;
public class Question7 {

	/*
	 * Case-Insensitive Join (map, distinct, sorted, Collectors.joining): 
	 * Given a List<String> of product tags with mixed casing and duplicates (e.g., "Java",
	 * "java", "STREAM", "Api"), normalize all tags to lowercase, remove duplicates,
	 * sort them alphabetically, and combine them into a single comma-separated
	 * string ("api, java, stream").
	 */
	public static void main(String args[])
	{
		List<String> productList = Arrays.asList("Java", "java", "python", "PythoN", "ai", "AI");
		
		String list = productList.stream()
		.map( normalize -> normalize.toLowerCase())
		.distinct()
		.sorted((a,b)-> a.compareTo(b))
		.collect(Collectors.joining(" , "));
		
		System.out.println(list);
	}
}
