package day4;

public class Constructor_Types_Demo {
	int x;
	int y;
	
	Constructor_Types_Demo()  //default constructor
	{
		x=10;
		y=20;
	}
	
	Constructor_Types_Demo(int a, int b) //Parameterized Constructor
	{
		x=a; 
		y=b;
	}
	void display() {
		System.out.println(x+y);
	}
	
	public static void main(String[] args) {
		
		Constructor_Types_Demo cm1 =new Constructor_Types_Demo(); //Invokes default constructor
		cm1.display();
		
		Constructor_Types_Demo cm2 =new Constructor_Types_Demo(110,200); //Invokes parameterized Constructor
		cm2.display();
	}
	
}
