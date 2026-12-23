package com.system.practisequestion;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
public class Question6 {

	public static void main(String args[]) {
		/*
		 * Distinct Strings + Join (Collectors.joining)
		 * 
		 * Given a List<String> containing duplicate city or word names, remove
		 * duplicates with distinct(), convert each to uppercase with map(), and combine
		 * them into a single comma-separated String using Collectors.joining(", ").
		 */
		List<String> city = Arrays.asList("BLR","DEL","GGN","KL","WB","INDR","PPI","GGN","KL");
		
		Stream<String> c 
		 = city.stream()
		.distinct()
		.map(n -> n.toUpperCase());
		
		String cityFilter = c.collect(Collectors.joining(" , "));
		//String cityF = c.collect(Collectors.joining(" , "));
		System.out.println(cityFilter);
		//System.out.println(cityF);
		
	}
}
