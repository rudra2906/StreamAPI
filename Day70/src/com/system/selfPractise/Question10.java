package com.system.selfPractise;

import java.util.stream.Collectors;
import java.util.*;
public class Question10 {
	/*
	 * Character Frequency (chars, mapToObj, groupingBy): 
	 * Given a single String (e.g., "programming"), convert it into a stream of characters, ignore spaces,
	 * group each character with its occurrence count into a Map<Character, Long>,
	 * and print only the characters that appear more than once.
	 */
	public static void main(String args[]) 
	{
		String input = "Programming";
		
		Map<Character, Long> map= input.toLowerCase()
		.chars()
		.mapToObj(s->(char)s)
		//.forEach(s-> System.out.println(s));
		//.collect(Collectors.toList());
		.collect(Collectors.groupingBy(s->s, Collectors.counting()));
		
		
		System.out.println(map.keySet());
		System.out.println(map.values());
	}
}
