package com.system.practise;

import java.util.Arrays;
import java.util.List;

public class PractiseFlatMap {

	public static void main(String args[]) 
	{
		// flat map -> it converts the nested collection to 1d 
		
		List<List<String>> cityNames = Arrays.asList(Arrays.asList("BLR","PUNE"),Arrays.asList("INDORE","BHOPAL"),Arrays.asList("GURUGRAM","DELHI"));
		
		cityNames.stream()
		.flatMap(city -> city.stream())
		.filter( n-> n.length() > 3)
		.forEach(p->System.out.println(p));
	}
	
}
