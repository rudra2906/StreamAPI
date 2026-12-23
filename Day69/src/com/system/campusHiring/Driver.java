package com.system.campusHiring;

import java.util.*;
import java.util.stream.Collectors;
public class Driver {
	
	public static void main(String args[]) 
	{
		Student s1 = new Student("Rudransh", "Karnataka", 24, 92.0);
		Student s2 = new Student("Ishit", "Bihar", 23, 90.0);
		Student s3 = new Student("Vidit", "Karnataka", 22, 78.0);
		Student s4 = new Student("Ayush", "MP", 25, 99.0);
		Student s5 = new Student("Himanshu", "MP", 22, 89.0);
		Student s6 = new Student("Abdal", "Karnataka", 28, 42.0);
		Student s7 = new Student("akash", "Karnataka", 27, 98.0);
		Student s8 = new Student("Madhur", "Delhi", 26, 42.0);
		
		List<Student> student = new ArrayList<Student>();
		
		student.add(s1);
		student.add(s2);
		student.add(s3);
		student.add(s4);
		student.add(s5);
		student.add(s6);
		student.add(s7);
		student.add(s8);
		
		List<Student>studentFiltered = student.stream()
		.filter( s-> s.getState().equals("Karnataka"))
		.filter(s -> s.getAge() >= 23)
		.filter( m-> m.getPercentage()>89.0)
		.map(n-> {n.setName(n.getName().toUpperCase()); return n;})
		.collect(Collectors.toList());
		
		
		System.out.println(studentFiltered );
		System.out.println("Total Count: "+studentFiltered.stream().count());
	}
	
}
