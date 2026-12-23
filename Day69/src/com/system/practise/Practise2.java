package com.system.practise;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Practise2 {

	public static void main(String args[]) {
		List<Integer> listNumber = Arrays.asList(9, 8, 7, 6, 5, 4, 3, 2);

		Stream<Integer> listNumberStream = listNumber.stream().map(n -> n * 5);
		
		listNumberStream.forEach(n -> System.out.println(n));
		
		try 
		{
			List<Integer> list = listNumberStream.collect(Collectors.toList());
			System.out.println(list);
		}catch(Exception e) 
		{
			System.out.println(e.getMessage());
		}
	}

}
