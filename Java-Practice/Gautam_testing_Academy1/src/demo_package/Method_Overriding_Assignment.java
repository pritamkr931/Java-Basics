package demo_package;

class Great_Grand_Praent
{
	void math()
	{
		int a=10, b = 20;
		System.out.println("Addition of a and b is "+ (a+b));
	}
}

class Grand_Praent extends Great_Grand_Praent
{
	void math()
	{
		int a=10, b = 20;
		System.out.println("Multiplication of a and b is "+ (a*b));
		super.math();
	}
}

class Praent extends Grand_Praent
{
	void math()
	{
		int a=10, b = 20;
		System.out.println("Subtraction of a and b is "+ (a-b));
		super.math();
	}
}

public class Method_Overriding_Assignment extends Praent {

	void math()
	{
		int a=10, b = 20;
		System.out.println("Division of b and a is "+ (b/a));
		super.math();
	}
	public static void main(String[] args) {
		Method_Overriding_Assignment mo = new Method_Overriding_Assignment();
		mo.math();
		
	}

}
