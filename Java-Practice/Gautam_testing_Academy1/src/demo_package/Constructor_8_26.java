package demo_package;

public class Constructor_8_26 {

	public Constructor_8_26() //Constructor creation and below are the method creation
	{
		System.out.println("Constructor without static keyword");
	}
	
	static void Method()
	{
		System.out.println("Method with static keyword");
	}
	
	void Method(int a)
	{
		System.out.println("Method without static keyword returns " + a);
	}
	
	public static void main(String[] args) {
System.out.println("Assignment 1: Constructor");
	Constructor_8_26 c1 = new Constructor_8_26();
System.out.println("\nAssignment 3: Method OverLoading using static and non-static method");
	c1.Method(); //Method OverLoading using static and non-static method
	c1.Method(5);
	

	}

}
