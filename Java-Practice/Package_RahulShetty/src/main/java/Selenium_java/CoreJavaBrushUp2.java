package Selenium_java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushUp2 {

	public static void main(String[] args) {
		// Array List
		ArrayList <String> a = new ArrayList<String> ();
		
		a.add("Pritam");
		a.add("Kumar");
		a.add("Address");
		
		System.out.println(a.get(2));
		System.out.println("First element in Array List: " + a.getFirst());
		System.out.println("Last element in Array List: " + a.getLast());

		
		// To print all values of ARRAYlist using for loop
		
		for(int i=0; i<a.size(); i++)  // in array- array.length used to get the size of array, similarly in ArrayList- use size() method to know the length of ArrayList
		{
			System.out.println(a.get(i));
		}
		
		//Enhanced for Loop
		
		System.out.println("------Using Enhanced loop to print elements present in ArrayList");
		
		for( String s:a)
		{
			System.out.println(s);
		}
		
		// Program to find an Element in ArrayList
		System.out.println(a.contains("Kumar"));
		
		//String array for reference
		String arrStr[]= {"new", "Array"};
		
		// To use ArrayList methods in array, we need to change the array into ArrayList
		List<String> al = Arrays.asList(arrStr);
		System.out.println(al.contains("Kumar"));
	}

}
