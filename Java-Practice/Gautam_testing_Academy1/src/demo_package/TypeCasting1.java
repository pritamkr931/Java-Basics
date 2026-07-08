package demo_package;


public class TypeCasting1 {
	public static void main(String[] args) {
		
	System.out.println("---------------------Widenning---------------");
	//short to int
	short s =100;
	int i =s;//Implicitly
	System.out.println("Short to Int implicitly "+i);
	
	int i1=(int)s; //Explicitly
	System.out.println("Short to Int explicitly "+i1);
	
	//long to float
	long l = 10050;
	float f = l;//Implicitly
	System.out.println("long to float implicitly "+f);
	
	float f1 = (float)l; //Explicitly
	System.out.println("long to float explicitly "+f1);
	
	
	//int to double
	int a = 10;
	double d=a;//Implicitly
	System.out.println("int to double implicitly "+d);
	
	double c = (double)a; //Explicitly
	System.out.println("int to double explicitly "+c);
	
	//byte to double
	byte b= 10;
	double d2=b;//Implicitly
	System.out.println("byte to double implicitly "+d2);
	
	byte b1= 10;
	double d4=(double)b;//Explicitly
	System.out.println("byte to double explicitly "+d4);
	
	System.out.println("---------------------Narrowing---------------");
	
	//int to short
	int i2 = 10;
	short s1= (short)i2; //Explicitly
	System.out.println("Int to Short explicitly "+s1);
	
	//double to int
	double d1 =30.5;
	int e = (int)d1; //Explicitly
	System.out.println("double to Int explicitly "+e);
	
	//double to byte
	double d3= 105.5;
	byte b2=(byte)d3;
	System.out.println("double to Byte explicitly "+b2);
	
	//float to long
	float f2= 100.05f;
	long l1 = (long)f2; //Explicitly
	System.out.println("float to long explicitly "+l1);
	
	
	}
}