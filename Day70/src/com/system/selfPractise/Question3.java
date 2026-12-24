package com.system.selfPractise;


import java.util.*;
public class Question3 {

	/*
	 * Given a List<String> of names containing duplicates, remove the duplicates,
	 * keep only names whose length is greater than 4, sort them by length in
	 * descending order, skip the first 1, and print the remaining names using
	 * forEach().
	 */
	public static void main(String args[]) 
	{
		List<String> list = Arrays.asList("Rudransh","rudyy", "ishitt",  "rudyy","sinchnan","Rudransh","a","b");
		
		list.stream()
		.distinct()
		.filter( name-> name.length() > 4 )
		.sorted( (a,b) -> b.length() - a.length())
		.skip(1)
		.forEach(print -> System.out.println(print));
	}
}
