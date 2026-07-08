package day3;

public class Two_mutli_dimens_array {

	public static void main(String[] args) {
		
		//Declaration of array
		int a[][]= new int[3][2];
		
		//storing/ inserting the values
		a[0][0]=10;
		a[0][1]=20;
		
		a[1][0]=30;
		a[1][1]=40;
		
		a[2][0]=15;
		a[2][1]=25;
		
		//2. Storing values in an array without specifying size or without declaring before
		// int b[][]= {{50,60},{70,80},{90,100}}; //every row with two values i.e. 1st column one and 2nd column one
		
		//3. To find the length of an array
		
		System.out.println("Number of rows: " + a.length); // it'll return only the row nos.
		
		//3. Above one only provide the rows, the way it used for single dimensional. But to get the no. of columns, we need to use the below one 
		System.out.println("Number of columns: " + a[0].length); //it'll return the no. of columns present in array
		
		//4. Read all values present in array
		for (int i=0; i<a.length; i++) {
			for(int j=0; j<a[i].length;j++) {
				System.out.println(a[i][j]);
			}
		}
		
		//4. Read all values using enhanced for loop
		for(int r[]:a) {
			for(int i:r) {
				System.out.println(i);
			}
		}
	}

}
