package com.system.selfPractise;

import java.util.*;
import java.util.stream.Stream;
public class Question9 {

	/*
	 * Merge Two Streams (Stream.concat, distinct, sorted, findFirst): 
	 * Given two separate List<Integer> lists of scores from two exam batches, merge them into
	 * a single stream using Stream.concat(), remove duplicates, sort in descending
	 * order, skip the highest score, and retrieve the second-highest score safely
	 * using findFirst() and orElse(-1).
	 */
	
	public static void main(String args[]){
		List<Integer> listFirst = Arrays.asList(90,80,76,65,57,43,39,21,10,76,65,57,0,-39);
		List<Integer> listSecond = Arrays.asList(90,0,6,10,96,65,57,0,-9,3);
		
		Integer element =
		Stream.concat(listFirst.stream(), listSecond.stream())
		.distinct()
		.sorted((a,b)-> b.compareTo(a))
		.skip(1)
		.findFirst()
		.orElse(-1);
		
		
		System.out.println(element);
	}

}
