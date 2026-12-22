package com.system.practise;

import java.util.ArrayList;
import java.util.List;

public class Driver {

	public static void main(String[] args) {
		// storing data
		List<String> names = new ArrayList<>();
		names.add("Tanu");
		names.add("Prags");
		names.add("Rudy");
		names.add("ayush");

		// process data
		for (String name : names) {
			if (name.startsWith("P")) {
				System.out.println(name);
			}
		}
	}

}
