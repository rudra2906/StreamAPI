package com.system.selfPractise;

public class Question13 {

	/*
	 * String.chars() returns an IntStream of ASCII/Unicode values—not characters
	 * directly. Use .mapToObj(c -> (char) c) to convert it into a Stream<Character>
	 * 
	 * First Non-Repeating Character
	 */

	public static void main(String args[]) {
		String name = "Rudransh Patel".toLowerCase();

		name.chars().mapToObj(c -> (char) c).forEach(s -> System.out.println(s));

		//first non repeating char
		
		Character first =name.chars()  // into intstream
		.mapToObj(c->(char)c) // ascii into character
		.filter(s -> name.indexOf(s) == name.lastIndexOf(s) ) // comparing its index
		.findFirst()
		.get();
		System.out.println("First non Repeating character: "+first);
	}

}
//question
//find the length of longest substring without repeating characters
//find name starting with R