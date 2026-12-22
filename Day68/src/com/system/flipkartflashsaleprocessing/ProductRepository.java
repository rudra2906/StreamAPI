package com.system.flipkartflashsaleprocessing;

import java.util.*;

public class ProductRepository {

	private static List<ProductModel> products = new ArrayList<ProductModel>();

	static {
		products.add(new ProductModel("Grinder", "Electronics", 820));
		products.add(new ProductModel("Refrigiator", "Electronics", 19000));
		products.add(new ProductModel("Iphone", "Mobile", 120000));
		products.add(new ProductModel("Sim Tray", "Mobile Accessories", 180));
		products.add(new ProductModel("Televison", "Electronics", 170000));
		products.add(new ProductModel("Tshirt", "Cloths", 999));
	}

	public static void addProducts(ProductModel p) {
		products.add(p);
	}

	public List<ProductModel> viewAllProduct() {
		return products;
	}
}
