package day6;

public class AnimalSuper {
	
	String color ="White";
	void eating() {
		System.out.println("Eating----");
	}
	
	AnimalSuper(){
		System.out.println("Animal is defined");
	}
}

class Dog extends AnimalSuper{
	
	String color = "Black";
	
	void displaycolor() {
		System.out.println(color);
		System.out.println(super.color);
	}
	
	void eating() {
		super.eating(); //calling Parent class method using super keyword 
		System.out.println("Eating bone------");
	}
	
	Dog(){
		super();
		System.out.println("Dog is defined under Animal");
	}

}
