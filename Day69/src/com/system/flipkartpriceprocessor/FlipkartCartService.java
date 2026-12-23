package com.system.flipkartpriceprocessor;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlipkartCartService {

	public static void main(String args[]) {
		List<Integer> itemPrice = Arrays.asList(123, 50, 2232, 938, 234, 926, 648, 32, 796, 451);

		List<Integer> itemPriceFilter = itemPrice.stream().filter(n -> n >= 500).map(n -> n + 50)
				.collect(Collectors.toList());

		System.out.println(itemPriceFilter);

		/*
		 * Question -> Build a second stream pipeline on the same source list to compute
		 * and print the total number of qualifying items using count() (note its return
		 * type).
		 * 
		 */

		Long count = itemPrice.stream().filter(n -> n >= 500).map(n -> n + 50).count();

		System.out.println("Total Number of count: " + count);

	}

}
/*
 * Explain in 2 lines why applying filter() before map() improves performance
 * compared to map() before filter(). because map() transforms all the elements
 * from one state to another and in that may be some of the elements is not
 * required to process because of criteria that why first filter() then map()
 * improves the performance
 */
