package com.system.selfPractise;

import java.util.*;
import java.util.stream.Stream;
public class Question6 {

	/*
	 * Min, Max & Sum (mapToInt, min, max, orElse): 
	 * Given a List<Integer> of transaction amounts containing duplicates and negative/zero values, keep only
	 * positive amounts (> 0), remove duplicates, and compute three separate
	 * results: the minimum amount, the maximum amount (using orElse(0) for
	 * empty-stream safety), and the total sum using mapToInt().sum().
	 */

	public static void main(String args[]) {
		List<Integer> transactionAmount = Arrays.asList(90,80,76,65,57,43,39,21,10,76,65,57,0,-39);
		
		Stream<Integer>filteredTransactionAmount = transactionAmount.stream()
		.filter( n-> n>0 )
		.distinct();
		
		int maximumTransactionAmount = filteredTransactionAmount.max((a,b) -> a-b).orElse(0);
		
		
		
		Stream<Integer>transactionAmountMinimum = transactionAmount.stream()
				.filter( n-> n>0 )
				.distinct();
		int minimumTransactionAmount = transactionAmountMinimum.min((a,b) -> a-b).orElse(0);
		
		
		
		Stream<Integer>transactionAmountMaximum = transactionAmount.stream()
				.filter( n-> n>0 )
				.distinct();
		int sum = transactionAmountMaximum.mapToInt(s-> s).sum();
		
		System.out.println("Sum: "+sum);
		System.out.println("Maximum Transaction Amount: "+ maximumTransactionAmount);
		System.out.println("Minimum Transaction Amount: "+ minimumTransactionAmount);
		
	}
}
