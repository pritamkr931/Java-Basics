package day8;

public class ExceptionExamples {

	public static void main(String[] args) {

		System.out.println("Program started");
		System.out.println("Program running");

		int a1 = 100;

		try
		{
			System.out.println(a1/0); // Throws ArithmeticException
		}
		catch(ArithmeticException ae)
		{
			System.out.println("Entered into catch block");
		}

		String s =null;
		
		try
		{
			System.out.println(s.length()); // Throws NullPointerException
		}
		catch(Exception e)
		{
			System.out.println("Entered into catch block");
		}

		String s1 ="abc";
		try
		{
		int i = Integer.parseInt(s1); // Throws NumberFormatException
		}
		catch(Exception e)
		{
			System.out.println("Entered into catch block");
		}
		
		int a[] = new int[5];
		try
		{
		a[10] = 100; //Throws ArrayIndexOutOfBoundsException
		}
		catch(Exception e)
		{
			System.out.println("Entered into catch block");
		}

		System.out.println("Program completed");
		System.out.println("Program exited");
	}

}
