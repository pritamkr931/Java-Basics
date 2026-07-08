package demo_package;

class Parent {
	void parent()
	{
		System.out.println("Non-static parent ");
	}
}

class Child1 extends Parent{
	void child1()
	{
		System.out.println("Child 1 ");
	}
}

class Child2 extends Parent{
	void child2()
	{
		System.out.println("Child 2 ");
	}
}

public class Mock_Interview extends Parent{

	void child3()
	{
		System.out.println("Child 3 ");
	}
	public static void main(String[] args) {
//		String s = "Pritam";
//		String s1= "Kumar";
//		
//		System.out.println("Concat:\n"+ s.concat(" "+ s1));
		
		Mock_Interview m = new Mock_Interview();
		m.parent();
		m.child3();
		Child2 c2 = new Child2();
		c2.child2();
		Child1 c1 = new Child1();
		c1.child1();
		
	}

}
