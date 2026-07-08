package day10;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

	public static void main(String[] args) {
		
		// How to declare HashMap
		HashMap <Integer,String> hm = new HashMap <Integer,String> ();
		
		// how to add pairs in HashMap
		hm.put(101, "John");
		hm.put(102, "Jon");
		hm.put(103, "Joy");
		hm.put(104, "Jason");
		hm.put(105, "Josh");
		
		System.out.println(hm);
		
		//How to remove a pair from HashMap
		hm.remove(104); // In HashMap, there is no index use, so we use key to remove any value
		
		//How to read elements from HashMap [Reading pairs using for loop
		
		for(Map.Entry m:hm.entrySet())
		{
			System.out.println(m.getKey()+ " "+m.getValue());
		}
		
		
	}

}

