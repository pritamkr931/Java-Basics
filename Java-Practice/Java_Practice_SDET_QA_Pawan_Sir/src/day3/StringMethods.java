package day3;

public class StringMethods {
	public static void main(String args[]) {
		
		String s =" Welcome ";
		String s1 = "Home";
		
		System.out.println(s);
		
		System.out.println(s.length()); // length() method to find the length of string
		
		System.out.println(s.concat(s1)); // concat() method to append two string together
		
		System.out.println(s.trim()); //trim() method to remove before and after spaces from string
		
		System.out.println(s.charAt(3)); // charAt() method to return a character for the string
		
		System.out.println(s.contains("Wel")); // contains() method is used to verify if sequence present in string or not
		
		System.out.println(s.contains("wel"));
		
		System.out.println(s.equals(" Welcome ")); // equals() method to verify string is same or not
		
		System.out.println(s.equals(" welcome "));
		
		System.out.println(s.equalsIgnoreCase(" welcome ")); //equalsIgnoreCase() method to ignore the strings cases either upper or lower
		
		String s2= "My name is Pritam"; 
		
		System.out.println(s2.replace('a','d')); // replace() method to replace a character from the string
		
		System.out.println(s2.replace("name", "preference")); // replace() method to replace a substring from a string
		
		System.out.println(s.substring(0,4)); // substring() method to find a sub-string between two index
		
		System.out.println(s.toLowerCase()); // toLowerCase() method to change the string into LowerCase
		
		System.out.println(s.toUpperCase()); // toUpperCase() method to change the string into UpperCase
	}
}
