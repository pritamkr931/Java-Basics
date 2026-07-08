package day7_AccessModifiers;

class A
{
	private int a =10; // private variable can be accessed only within the same class
	private void show() // private method can be accessed only within the same class
	{
		System.out.println("Value of a is "+ a);
	}
}

public class Private {

	public static void main(String[] args) {
		
		A aobj = new A();
		
		aobj.a=20; // aobj.a = 20; ❌ ERROR: 'a' has private access in class A
		aobj.show(); // aobj.show(); ❌ ERROR: 'show()' has private access in class A

	}

}
