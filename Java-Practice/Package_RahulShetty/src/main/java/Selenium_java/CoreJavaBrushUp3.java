package Selenium_java;

public class CoreJavaBrushUp3 {

	public static void main(String[] args) {
		
	// Using 'new' word to create String object
//	String s = new String("Practice of Rahul Shetty Academy");

	// String Literal - way to create String
	String s1 = "Practice of Rahul Shetty Academy";
	
	// To remove the spaces between two words
	String[] splitStr = s1.split(" ");
	
	// To print the array after removing the spaces
	for(int i=0; i<splitStr.length; i++)
	{
		System.out.println(splitStr[i]);
	}
	System.out.println("........." +s1+ "...........");
	
	// To print the characters present in array
	for(int j=0; j<s1.length(); j++)
	{
		System.out.print(s1.charAt(j));
	}
	
	System.out.println();
	System.out.println(".........Reverse of Array " +s1+ "...........");
	
	// To print the characters in reverse from array
	for(int j=s1.length()-1; j>=0; j--)
	{
		System.out.print(s1.charAt(j));
	}
	
	}

}
