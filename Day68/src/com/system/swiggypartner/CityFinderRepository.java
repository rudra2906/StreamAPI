package com.system.swiggypartner;

import java.util.*;

public class CityFinderRepository {

	private static List<String> cities = new ArrayList<String>();
	static {

		cities.add("Pipariya");
		cities.add("Mumbai");
		cities.add("Panchmari");
		cities.add("Mysuru");
		cities.add("Mansarovar");
		cities.add("Delhi");
		cities.add("mangaluru");
		cities.add("Chennai");
		cities.add("MADURAI");
	}

	public static void addCities(String cityName) {
		cities.add(cityName);
	}

	public List<String> viewAllCities() {
		return cities;
	}

}
