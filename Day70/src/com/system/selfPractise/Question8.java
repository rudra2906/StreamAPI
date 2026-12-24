package com.system.selfPractise;

import java.util.*;
import java.util.stream.Collectors;
public class Question8 {

	/*
	 * Frequency Grouping (Collectors.groupingBy, Collectors.counting):
	 *  Given a List<String> of order statuses (e.g., "DELIVERED", "CANCELLED", "PENDING",
	 * "DELIVERED"), group them into a Map<String, Long> showing the count of each
	 * status, then print the result.
	 */

	public static void main(String args[])
	{
		List<String> orderStatuses = Arrays.asList("DELIVERED", "CANCELLED", "PENDING", "DELIVERED", "PENDING", "DELIVERED");
		
		Map<String,Long>map = orderStatuses.stream()
		.collect(Collectors.groupingBy(s->s, Collectors.counting()));
		System.out.println(map.keySet());
		System.out.println(map.values());
	}
}
