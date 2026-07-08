package day5;

public class ConstructorOverlaoding {
	
	ConstructorOverlaoding(int a, int b)
	{
		System.out.println(a+b);
	}
	
	ConstructorOverlaoding(double a, int b)
	{
		System.out.println(a+b);
	}
	
	ConstructorOverlaoding(double a, double b)
	{
		System.out.println(a+b);
	}
	
	ConstructorOverlaoding(int a, int b, int c)
	{
		System.out.println(a+b+c);
	}
	
	public static void main(String[] args) {
		
		ConstructorOverlaoding co = new ConstructorOverlaoding(10, 30);
		ConstructorOverlaoding co1 = new ConstructorOverlaoding(20.5, 20);
		ConstructorOverlaoding co2 = new ConstructorOverlaoding(20.5, 29.5);
		ConstructorOverlaoding co3 = new ConstructorOverlaoding(20, 20, 20);
	}
}
