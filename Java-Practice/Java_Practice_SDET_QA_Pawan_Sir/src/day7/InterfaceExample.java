package day7;

interface A
{
	int x = 100;  // here variable is already static and final
	
	void a1(); // abstract method in interface
}

public class InterfaceExample implements A {
	
	public void a1()
	{
		System.out.println(x+x);
	}
	
	public static void main(String[] args) {
		InterfaceExample t = new InterfaceExample(); //object creation using main class
		t.a1();

		A a = new InterfaceExample();  // object created using A class, but initiation we are using Test class only
		a.a1(); 
	}

}
