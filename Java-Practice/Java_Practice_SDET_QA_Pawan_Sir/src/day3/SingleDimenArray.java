package day3;

public class SingleDimenArray {

	public static void main(String[] args) {

		int a[]= new int[3]; //1. declared array with size 5, starting index 0 and last index 4
		
		//2. storing/inserting values in array
		
		a[0]=10;
		a[1]=20;
		a[2]=30;
		
		//2. Storing values in an array without specifying size or without declaring before
		int b[]= {50,60,70};
		
		//3. prints length/size of an array
		System.out.println("Length of an array is " + b.length);
		
		//4. Read specific value
		System.out.println(a[2]);
		
		//4. Read all values present in array
		for(int i=0; i<b.length; i++) {
			System.out.println( b[i]);
		}
		
		// Read all values using enhanced for loop
		for(int i:a) {
			System.out.println(i);
		}
	}

}
