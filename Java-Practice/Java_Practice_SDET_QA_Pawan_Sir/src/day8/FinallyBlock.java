package day8;

public class FinallyBlock {

	public static void main(String[] args) {

		System.out.println("Program started");

		int a = 100;

		//Scenario-1: Exception doesn't occur
		try
		{
			System.out.println(a/2 ); // Throws ArithmeticException
		}
		catch(Exception e)
		{
			System.out.println("Entered into catch block");
		}
		finally
		{
			System.out.println("Entered into finally Block1");
		}

		//Scenario-2: Exception occurred & not handled
		try
		{
			System.out.println(a/0); // Throws ArithmeticException
		}
		catch(NullPointerException e)
		{
			System.out.println("Entered into catch block");
		}
		finally
		{
			System.out.println("Entered into finally Block2");
		}

		//Scenario-3: Exception occurred & handled
		try
		{
			System.out.println(a/0); // Throws ArithmeticException
		}
		catch(Exception e)
		{
			System.out.println("Entered into catch block");
		}
		finally
		{
			System.out.println("Entered into finally Block3");
		}

		System.out.println("Program exited");
	}

}
