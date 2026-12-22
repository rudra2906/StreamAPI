package com.system.practise;

import java.util.stream.Collectors;

public class StreamPractise2 {

	/*
	 * collection is used to store the data Stream is used to process the data
	 */

	public static void main(String args[]) {
		java.util.List<String> name = new java.util.ArrayList<String>();
		name.add("Rudransh Patel");
		name.add("Ishit Verma");
		name.add("Vidit");
		name.add("Ishika");
		name.add("Vansh");
		name.add("Ayush");

		// converting to stream
		java.util.stream.Stream<String> stream = name.stream();

		// transform Stream -> that will return the type of Stream
		java.util.stream.Stream<String> transformedStream = stream.map(n -> n.toLowerCase());

		// filter
		java.util.stream.Stream<String> filteredStream = transformedStream.filter(f -> f.startsWith("v"));

		// converting back to collection type
		java.util.List<String> names = filteredStream.collect(Collectors.toList());

		System.out.println(names);

		// this into Single Line

		java.util.List<String> listOfName = name.stream().map(l -> l.toLowerCase()).filter(f -> f.startsWith("i"))
				.collect(Collectors.toList());

		System.out.println("Filtered by using Stream Api only starts with i: " + listOfName);
	}

}
/*
 * what is stream Api ? why do we need stream Api when we can do with
 * traditional loop?
 * 
 * collection -> collection main purpose is used to store the data. Stream Api
 * -> Stream Api main purpose is to process the data
 * 
 * The operations in stream source -> It is a collection 
 * 1. Intermediate
 * operation -> The operation that return the stream object means input is stream and output is stream. that allow chain multiple filter together return
 * type of intermediate operations is stream 
 * 2. Terminal operation -> It return the non stream. that triggers the stream operations no terminal operation
 * then no stream will execute
 * 
 * Stream Api -> it process the sequenced data with some operation
 *
 */
