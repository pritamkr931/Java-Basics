package day7;


interface Animal
{
	String s = "Animal sound";
	
	void Run();
	
}

interface Dog extends Animal
{
	void Run1();
}

public class MultipleInterface implements Dog, Animal {

	public static void main(String[] args) {
		MultipleInterface mi = new MultipleInterface();
		
		mi.Run();
		mi.Run1();
	}

	@Override
	public void Run1() {
		System.out.println("Dog barks");
		
	}
	
	public void Run() {
		System.out.println(s);
	}

}
