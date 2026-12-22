package com.system.questions;

import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Trap2 {

	public static void main(String args[]) {
		HashMap<String, String> cityCodes = new HashMap<String, String>();
		cityCodes.put("BPL", "Bhopal");
		cityCodes.put("MUM", "Mumbai");
		cityCodes.put("DEL", "Delhi");
		cityCodes.put("BLR", "Banglore");
		cityCodes.put("GGN", "Gurugram");

		List<Entry<String, String>> cityFilter = cityCodes.entrySet().stream()
				.filter(city -> city.getValue().startsWith("B") || city.getValue().startsWith("M"))
				.collect(Collectors.toList());

		System.out.println(cityFilter);
	}

}
/*
 * Comments: Explain in 2 lines what "streams are lazy" means and why
 * map.stream() fails to compile.
 * 
 * Streams are lazy it means it that if terminate operation is not used then it will not trigger 
 * 
 * map.stream() -> fails to compile because map does not implements collection 
 */
