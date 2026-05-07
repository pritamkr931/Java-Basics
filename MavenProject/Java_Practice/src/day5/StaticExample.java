package day5;

public class StaticExample {
	
	static int a =10; // static variable
	int b= 20; //non-static variable
	
	static void m1() //static method
	{
		System.out.println("m1 is Static method");
	}
	
	void m2() // non-static method
	{
		System.out.println("m2 is not Static method");
	}
	
	void m3()
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
		
	}
	public static void main(String[] args) {
		
		System.out.println(a); // accessed static variable without creating object
		m1(); // call static method without using/ creating Object
		
//		System.out.println(b); //incorrect, as 'b' is non-static variable
//		m2(); // incorrect, as m2() is non-static method
		
		//Static method can also accessible to non-static stuff but through object
		StaticExample se = new StaticExample();
		System.out.println(se.b); //non-static variable through object
		se.m2(); //non-static method through object
		
		se.m3();
	}

}
