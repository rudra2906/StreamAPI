package com.system.citynames;

import java.util.stream.Collectors;

public class CityNormalization {

	public static void main(String args[]) {
		// this is my data base -> repository
		java.util.List<String> cityNames = new java.util.ArrayList<String>();

		cityNames.add("Bengaluru");
		cityNames.add("MUMBAI");
		cityNames.add("delhi");
		cityNames.add("Chennai");
		cityNames.add("KOLKATA");
		cityNames.add("pune");

		// converting to stream pipline --> intermediate operation ->
		java.util.stream.Stream<String> cityStream = cityNames.stream();
		cityStream = cityStream.map(c -> c.toLowerCase());

		// terminal operation
		java.util.List<String> normalizeCityNames = cityStream.collect(Collectors.toList());

		System.out.println("Input size: " + cityNames.size());
		System.out.print("Output Size: " + normalizeCityNames.size());

	}

}

/*
 * In Comments: State in 2 lines why Stream does not have a get() method or
 * store data, and how Collection.stream() bridges storage and processing.
 * Stream does not store the elements that why it does not have the get method
 * stream work is to process the data first the collection is converted to
 * stream then it processed to intermediate operation and then terminal
 * operation -> this return again list this is the process of bridge
 */
