package day7;

interface A3
{
	int a= 30;
	int b= 70;
	
	void sum();
}

class B3 implements A3
{
	public void sum()
	{
		System.out.println(a+b);
	}
}
public class Assign1Interface {

	public static void main(String[] args) {

		B3 b3 = new B3();
		
		b3.sum();

	}

}
