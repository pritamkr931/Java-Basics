package day7_AccessModifiers;



class A1
{
	int a =10; // default variable can be accessed within the package
	void show() // default method can be accessed within the package
	{
		System.out.println("Value of a is "+ a);
	}
}

public class Default {

	public static void main(String[] args) {
		
		A1 aobj = new A1();
		
		aobj.a=20; // accessible because class A1 is in the same package
		aobj.show(); // accessible because method has default access and main is in same package

	}

}