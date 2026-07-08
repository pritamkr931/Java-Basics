package demo_package;

public class Class_17_6_26 {

	public static void main(String[] args) {
		String s = "Prince"; String s1 = " ";
		String s3 = "Monday";
		String s4 = "Prince";
		String s5 = " 		Trim Function		";
		String s6 = "This is New DAY";
		
		
		System.out.println(s5);
		System.out.println(s5.trim());
		
		System.out.println(s6.length());
		
		System.out.println(s4.toUpperCase());
		System.out.println(s3.toLowerCase());
		
		System.out.println(s6.substring(10));
		System.out.println(s6.substring(5,15));
		
		System.out.println(s5.charAt(5));
		System.out.println(s4.indexOf('c'));
		
		System.out.println(s.concat(s1).concat(s3).concat(s1).concat(s4));
		
		System.out.println(s.matches(s4));
		
		System.out.println(s6.endsWith("Y"));
	}

}
