package day6;

class A1 // Parent class
{
	int a;
	void display() {
		System.out.println(a);
	}
}

class B1 extends A1 // Child class B inheriting parent class A properties
{
	int b;
	void print() {
		System.out.println(b);
	}
}

class C1 extends B1 // Child class inheriting parent class B properties
{
	int c;
	void show()
	{
		System.out.println(c);
	}
}

public class MultiLevelInheritance {


	public static void main(String[] args) {
		C1 cobj= new C1();
		cobj.a = 10; //A1
		cobj.b = 20; //B1
		cobj.c = 30; //C1

		cobj.display(); //A1
		cobj.print(); //B1
		cobj.show(); //C1
	}

}
