package day1;

public class Day1_Assignment {

	public static void main(String[] args) {
		//To print 'Hello' on screen and then print your name on a separate line
		System.out.println("Hello");
		System.out.println("Pritam Kumar");
		
		//To print the sum of two nos.
		int a=76;
		int b=34;
		System.out.println("Sum of a and b is " + (a+b));
		
		//To swap two numbers
		int x = 40;
		int y = 30;
		int temp = x+y;
		y= temp-y;
		x= temp-x;
		System.out.println("Swapped number is: "+ x + " & " + y);

		int x1=20;
		int y1=10;
		int temp1 = x1;
		x1=y1;
		y1=temp1;
		System.out.println("Swapped number is: "+ x1 + " & " + y1);
		
	}

}
