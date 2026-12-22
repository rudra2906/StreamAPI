package com.system.flipkartflashsaleprocessing;

import java.util.*;
import java.util.stream.Collectors;
public class FlipkartProcessing {

	public static void main(String args[]) 
	{
		ProductRepository productRepo = new ProductRepository();
		List<ProductModel>products = productRepo.viewAllProduct();
		
		//filter electronic product
		List<String>productWithFilter = products.stream()
				.filter(product -> product.getProductCategory().equalsIgnoreCase("Electronics"))
				.filter(product -> product.getPrice()>1000)
				.map(product -> "\nProduct Name: " +product.getProductName()+ "\nProducts Actual Price: " + product.getPrice() + "\nProducts Discounted Price: " + (product.getPrice()-product.getPrice()*(.10)))
		.collect(Collectors.toList());
	
		System.out.println("Original Product: "+ products);
		System.out.println("------------------");
		System.out.println("Filtered Product: "+productWithFilter);
	}
}
