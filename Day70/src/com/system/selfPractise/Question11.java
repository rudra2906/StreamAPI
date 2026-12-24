package com.system.selfPractise;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Question11 {

	/*Group city names by their length.
	 * */
	
	public static void main(String args[]) 
	{
		List<String> cityName = Arrays.asList("Banglore", "Banglore" , "Delhi", "Pipariya", "Bhopal", "Indore", "Noida", "Nagpur", "Pune");
	
		//grouping by name 
		Map<Object, List<String>> result = cityName.stream()
				.collect(Collectors.groupingBy(s-> s.length()));
		System.out.println("Grouping based on length of city: "+result);
		//frequency 
		Map<String,Long>nameFrequency = cityName.stream()
		.collect(Collectors.groupingBy(s->s , Collectors.counting()));
		System.out.println("Frequency: "+ nameFrequency);
		
	}
}
