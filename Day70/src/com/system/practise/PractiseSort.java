package com.system.practise;

import java.util.Arrays;
import java.util.List;

public class PractiseSort {

	public static void main(String args[]) {
		List<String> superCars = Arrays.asList("Ferrari SF90 Stradale", "Lamborghini Revuelto",
				"McLaren 750S", "Porsche 911 GT3 RS", "Bugatti Chiron Super Sport", "Koenigsegg Jesko",
				"Aston Martin Valkyrie", "Pagani Huayra", "Rimac Nevera", "Maserati MC20");

		superCars.stream()
		//.sorted((a,b) -> a.compareTo(b))
		.sorted((a,b) -> b.length() - a.length())
		.forEach(p -> System.out.println(p));
		
		
		superCars.stream()
		.sorted().forEach(p-> System.out.println(p));
	}
}