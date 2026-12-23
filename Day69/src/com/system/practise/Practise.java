package com.system.practise;

import java.util.*;
import java.util.stream.Collectors;

public class Practise {

	public static void main(String args[]) {
		List<Integer> list = Arrays.asList(9, 8, 7, 6, 5, 4, 3, 2, 1);
		List<Integer> list2 = Arrays.asList(90, 80, 70, 60, 50, 40, 30, 20, 10);
		List<String> listCity = Arrays.asList(null);
		// 1
		List<Integer>listOddSquare = Practise.oddSquare(list);
		System.out.println(listOddSquare);
		
		//2
		Practise.numberAboveThreshold(list2);
		
		System.out.println();
		
	}

	public static List<Integer> oddSquare(List<Integer> l) {
		return l.stream()
				.filter(o -> o % 2 != 0)
				.map(n -> n * n)
				.collect(Collectors.toList());
	}
	public static void numberAboveThreshold(List<Integer> l)
	{
		l.stream()
		.filter( g -> g>50)
		.map(m-> m*2)
		.forEach(s -> System.out.println(s));
	}
	
	public static long divisibleBy(List<Integer> l) 
	{
		return l.stream()
		.filter(d -> d%3 == 0 && d%5 == 0)
		.count();
	}
	
}
/*
 * 
 */
