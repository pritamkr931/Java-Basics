package day5;

public class AssignCalculation {

	int sum(int x, int y)
	{
		System.out.println("Sum of "+ x + " & " + y + " is " +(x+y));
		return (x+y);
	}
	
	int sum(int x, int y, int z)
	{
		System.out.println("Sum of "+ x + " , " + y + " & " + z + " is " +(x+y+z));
		return (x+y+z);
	}
	
	double sum(double x, double y)
	{
		System.out.println("Sum of "+ x + " & " + y + " is " +(x+y));
		return (x+y);
	}
	
	double sum(double x, double y, double z)
	{
		System.out.println("Sum of "+ x + " , " + y + " & " + z + " is " +(x+y+z));
		return (x+y+z);
	}
}
