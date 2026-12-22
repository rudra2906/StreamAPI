package com.system.practise;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamPractise {

	/*
	 * Stream is use to process the data
	 * 
	 */

	public static void main(String[] args) {
		java.util.List<String> list = new java.util.ArrayList<String>();

		list.add("Rudransh");
		list.add("Ayush");
		list.add("Ishit");

		// first convert collection to stream
		Stream<String> stream = list.stream();

		// transform all collection to another object
		Stream<String> transformedStream = stream.map(name -> name.toLowerCase());

		// applying filter
		// find the name start with i
		Stream<String> streamFilter = transformedStream.filter(name -> name.contains("i"));

		// convert again to list
		java.util.List<String> listTransform = streamFilter.collect(Collectors.toList());

		System.out.println(listTransform);

	}

}
