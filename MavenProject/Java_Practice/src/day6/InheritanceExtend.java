package day6;

class A // Parent class
{
	int a;
	void display() {
		System.out.println(a);
	}
}

class B extends A // Child class inheriting parent class properties
{
	int b;
	void print() {
		System.out.println(b);
	}
}

public class InheritanceExtend {

	public static void main(String[] args) {
		
		/*A aobj= new A(); // Object creation of parent class 
		aobj.a = 100;
		aobj.display();*/
		
		B bobj= new B();
		bobj.a = 10; //A
		bobj.b = 20; //B
		
		bobj.display(); //A
		bobj.print(); //B
		
	}

}
