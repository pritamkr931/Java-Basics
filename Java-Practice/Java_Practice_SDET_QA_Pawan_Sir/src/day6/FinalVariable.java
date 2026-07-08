package day6;

public class FinalVariable {

	final int speed =40; // final variable, so we cannot change this value
	
	public static void main(String[] args) {
		
		FinalVariable fv = new FinalVariable();
		
		fv.speed = 300; // will throw compile time error, as speed value is finalized as 40. But we are trying to get the value as 300, which is not possible
		
		System.out.println(fv.speed);
	}

}
