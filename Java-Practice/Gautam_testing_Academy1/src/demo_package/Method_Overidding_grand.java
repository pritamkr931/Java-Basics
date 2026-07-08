package demo_package;

class Grand_parent{
	public void test()
	{
		int a = 100;
		double b = 400.08f;
		System.out.println("Multiplication of grand parent elements: " + (a*b));
	}
}

class Parent1 extends Grand_parent{
	public void test()
	{
		int a = 200;
		double b = 300.08f;
		System.out.println("Multiplication of parent elements: " + (a*b));
//		super.test();
	}
}
public class Method_Overidding_grand extends Parent1{

	public void test()
	{
		int a = 300;
		double b = 200.08f;
		System.out.println("Multiplication of child elements: " + (a*b));
//		super.test();
	}
	public static void main(String[] args) {
		Method_Overidding_grand m1 = new Method_Overidding_grand();
//		m1.test();
	}

}
