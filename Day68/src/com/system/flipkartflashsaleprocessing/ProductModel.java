package com.system.flipkartflashsaleprocessing;

public class ProductModel {

	private String productName;
	private String productCategory;
	private double price;

	public ProductModel(String productName, String productCategory, double price) {
		this.productName = productName;
		this.productCategory = productCategory;
		this.price = price;

	}

	public String getProductName() {
		return this.productName;
	}

	public String getProductCategory() {
		return this.productCategory;
	}

	public double getPrice() {
		return this.price;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("\nProduct Name: ").append(productName);
		sb.append("\nProduct Category: ").append(productCategory);
		sb.append("\nPrice: ").append(price);

		return sb.toString();
	}
}
