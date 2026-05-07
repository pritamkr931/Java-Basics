package day6;

final class Bike1 // final class, so we cannot extend into child class
{
	int speed = 40;
	void run() 
	{
		System.out.println(speed);
	}
}

class Honda1 extends Bike1 // compile time error
{
	void run() 
	{
		
		System.out.println(super.speed);
	}
}

public class FinalClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
