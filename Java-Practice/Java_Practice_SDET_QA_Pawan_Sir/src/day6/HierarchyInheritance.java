package day6;

class Parent
{
	int a;
	void display()
	{
		System.out.println(a);
	}
}

class child1 extends Parent
{
	int b;
	void print()
	{
		System.out.println(b);
	}
}

class child2 extends Parent
{
	int c;
	void show()
	{
		System.out.println(c);
	}
}

public class HierarchyInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		child1 c1 = new child1();
		c1.a=100;
		c1.b=50;
		
		c1.display();
		c1.print();
		
		child2 c2 = new child2();
		c2.a=120;
		c2.c=150;
		
		c2.display();
		c2.show();
	}

}
