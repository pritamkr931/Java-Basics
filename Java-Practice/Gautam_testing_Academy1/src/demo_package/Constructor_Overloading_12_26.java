package demo_package;

public class Constructor_Overloading_12_26 {

	public Constructor_Overloading_12_26()
	{
		System.out.println("1st Constructor");
	}
	
	public Constructor_Overloading_12_26(int a)
	{
		System.out.println("2nd Constructor : " + a);
	}
	
	public Constructor_Overloading_12_26(int c, float d)
	{
		System.out.println("3rd Constructor : " + (c+d) );
	}
	
	public Constructor_Overloading_12_26(String s, char c)
	{
		System.out.println("4th Constructor : " + c + " " +s);
	}
	
	static void test(int m, int n)
	{
		System.out.println(m+n);
	}
	
	void test(int m, int n, int o)
	{
		System.out.println(m+n+o);
	}
	
	public static void main(String[] args) {
		
		System.out.println("ASSIGNMENT 1: Constructor OVerloading using object creation");
		Constructor_Overloading_12_26 c1= new Constructor_Overloading_12_26();
		new Constructor_Overloading_12_26(5);
		new Constructor_Overloading_12_26(35, 24.5f);
		new Constructor_Overloading_12_26("Pritam", 'I');
		
		System.out.println("ASSIGNMENT 2: Constructor Overloading with parameterized & non-parameterized method");
		test(2,3);
		c1.test(4, 6, 10);

	}

}
