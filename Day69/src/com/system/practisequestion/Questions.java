package com.system.practisequestion;

import java.util.*;
import java.util.stream.Collectors;
public class Questions {

	public static void main(String args[]) 
	{
		//Given a List<Integer>, skip the first 3 elements using skip(3), 
		//keep only even numbers using filter(), multiply each by 5 using map(), 
		//and collect into a List with Collectors.toList().
		List<Integer> list = Arrays.asList(9,8,7,6,5,4,3,2,1);
		
		List<Integer> filteredList = list.stream()
		.skip(3)
		.filter( f -> f%2 == 0)
		.map(m-> m*5)
		.collect(Collectors.toList());
		
		System.out.println(filteredList);
	}
}
