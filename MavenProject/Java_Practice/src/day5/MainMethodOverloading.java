package day5;

public class MainMethodOverloading {

	public static void main(String[] args) {
		MainMethodOverloading mmo = new MainMethodOverloading();
		System.out.println("Standard main() method");
		
		mmo.main();
		mmo.main(30);
	}
	
	public void main() {
		System.out.println("main() method overloaded without parameter");
	}
	
	public void main(int a)
	{
		System.out.println("main() method overloaded with integer parameter: " + a);
	}

}
