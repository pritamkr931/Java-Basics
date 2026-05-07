package day5;

/**
 * 
 */
public class ThisKeywordClass {

	/**
	 * @param args
	 */
	
	int a, b; //instance variables/ class variables
	
	void getValues(int a, int b) //method variables/ external variables
	{
		this.a=a; // this.a point-out the class variables
		this.b=b; // this.b point-out the class variables
	}
	
	void printValues()
	{
		System.out.println(a);
		System.out.println(b);
	}
	
	public static void main(String[] args) {
		
		ThisKeywordClass th = new ThisKeywordClass();
		th.getValues(20, 10);
		th.printValues();

	}

}
