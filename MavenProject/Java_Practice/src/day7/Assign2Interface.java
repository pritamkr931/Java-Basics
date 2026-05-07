package day7;

interface A4
{
	int a= 201;
	int b= 399;
	
	void add();
}

interface B4
{
	int x= 100;
	int y= 200;
	
	void mul();
}

class Calculation implements A4,B4
{
	public void add()
	{
		System.out.println(a+b);
	}
	
	public void mul()
	{
		System.out.println(x*y);
	}
}
public class Assign2Interface {

	public static void main(String[] args) {
		
		Calculation cal = new Calculation();
		
		cal.add();
		cal.mul();

	}

}
