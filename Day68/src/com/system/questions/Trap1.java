package com.system.questions;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Trap1 {

	public static void main(String args[]) {
		List<String> names = new ArrayList<String>();

		names.add("Rudransh");
		names.add("Ishit");
		names.add("elu");
		names.add("shw");
		names.add("Ayush");
		names.add("Himanshu");

		Stream<String> namesStream = names.stream().filter(name -> name.length() >= 4);

		System.out.println(namesStream.collect(Collectors.toList()));

		try {
			namesStream.forEach(System.out::println);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
