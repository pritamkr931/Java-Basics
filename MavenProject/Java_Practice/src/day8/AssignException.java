package day8;

public class AssignException {

	public static void main(String[] args) {
		
		int a =10;
		
		try {
		System.out.println(a/0);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Catch block found "+ e);
		}
		
		
		int b[] = null;
		try {
			System.out.println(b.length);
		}
		catch(NullPointerException e)
		{
			System.out.println("Catch block found "+ e);
		}
	
		String s ="abc";
		
		try {
			int i =Integer.parseInt(s);
			System.out.println(i);
		}
		catch(NullPointerException e)
		{
			System.out.println("Catch block found "+ e);
		}
	}

}
