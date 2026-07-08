package day3;

import java.util.Scanner;

public class Assignment_String {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String s = sc.next();
		String s1 = sc.next();
		
		System.out.println("1. -------------Compare two strings ignoring case differences------------");
		System.out.println(s1.equalsIgnoreCase(s));
		
		System.out.println("2. -------------Concatenate a given string to the end of another string------------");
		System.out.println(s.concat(s1));
		
		System.out.println("3. -------------Length of a given string------------");
		System.out.println(s.length());
		
		System.out.println("4. -------------Sub string of a given string b/w two specified positions------------");
		System.out.println(s.substring(0, 5));
		
		System.out.println("5. -------------Change the string into Upper case------------");
		System.out.println(s.toUpperCase());
		
		System.out.println("6. -------------Change the string into Lower case------------");
		System.out.println(s1.toLowerCase());
	}

}
