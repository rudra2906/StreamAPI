package com.system.campusHiring;

public class Student {
	private String name;
	private String state;
	private int age;
	private double percentage;

	public Student(String name, String state, int age, double percentage) {
		this.name = name;
		this.state = state;
		this.age = age;
		this.percentage = percentage;
	}

	public String getName() {
		return this.name;
	}

	public String getState() {
		return this.state;
	}

	public int getAge() {
		return this.age;
	}

	public double getPercentage() {
		return this.percentage;
	}
	public void setName(String value) 
	{
		this.name = value;
	}

	@Override
	public String toString() {
		return "\nName: " + this.name + "\nState: " + this.state + "\nAge: " + this.age + "\nPercentage: "
				+ this.percentage;
	}

}