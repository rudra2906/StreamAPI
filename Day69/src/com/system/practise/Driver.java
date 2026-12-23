package com.system.practise;

import java.util.Arrays;
import java.util.List;

public class Driver {

	public static void main(String[] args) {
		// task is to find the even number then multiply by 5 and count total numbers
		List<Integer> number = Arrays.asList(3, 9, 6, 7, 3, 2, 7);

		long totalNumber = number.stream().filter(e -> e % 2 == 0).map(m -> m * 5).count();
		System.out.println(totalNumber);
	}

}
