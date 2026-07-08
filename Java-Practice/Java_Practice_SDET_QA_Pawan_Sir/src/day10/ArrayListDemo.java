package day10;

import java.util.ArrayList;

public class ArrayListDemo
{

	public static void main(String[] args) {
		
		//How to declare ArrayList
		ArrayList list = new ArrayList();
		
		//How to add element values into ArrayList
		list.add("John");
		list.add("Smith");
		list.add(123);
		list.add('A');
		
		//How to find size of an arrayList
		
		System.out.println(list.size());
		System.out.println("List of list is "+ list);
		
		//How to remove elements/values from arraylist
		list.remove(2);
		System.out.println(list.size());
		System.out.println("List of list is "+ list);
		
		//How to read values from ArrayList
		
		System.out.println("Values under list is "+ list);
		
		// How to read each and every value, using for loop
		
		for(Object obj :list) {
			System.out.println(obj);
		}
	}

}
