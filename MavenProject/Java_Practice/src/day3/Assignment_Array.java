package day3;

import java.util.Scanner;

public class Assignment_Array {
	public static void main(String args[]) {
		int a[] = {10,30,40,20};
		Scanner sc =  new Scanner(System.in);

		// 1. To Calculate total sum values of an array
		System.out.println("------------------To Calculate total sum values of an array--------------");
		int temp=0;
		for(int i=0; i<a.length; i++) {

			temp=temp + a[i];
		}
		System.out.println("Sum values of array: "+ temp );

		// 2. To Search specific no. in an array
		System.out.println("------------------To Search specific no. in an array----------------");
		int comp = sc.nextInt(); //integer declaration and insertion in comp
		int i;
		for(i=0; i<a.length; i++) {
			if(comp==a[i]) {
				System.out.println("Number found at "+ i);
				break;
			}
		}
		if(i == a.length) {
			System.out.println("Number not found in array");
		}

		// 3. Define an array with some string values, java program to search specific string in an array
		System.out.println("------Define an array with some string values, java program to search specific string in an array---------");
		String s[]= {"temp", "temp1", "temp2", "temp3"};
		int j;
		String comp1 = sc.next(); //string declaration and insertion in comp1

		for(j=0; j<s.length; j++) {
			if(comp1.equals(s[j])) { // comparison of string with string  (if compare comp1 == s[j], it'll give error. Here comp1 will act as integer, not as string)
				System.out.println("Number found at "+ j);
				break;
			}
		}
		if(j == s.length) {
			System.out.println("String not found in array");
		}
		
		
		// 4. To print even and odd nos. in an array
		
		System.out.println("------Print even and odd nos. in an array---------");
		int c[]= {2,3,485,727,3898,9890,1,9};
		int k;
		
		for(k=0; k<c.length; k++) {
			if(c[k]%2 == 0) {
				System.out.println("Even nos. are "+ c[k]);
			}
		}
		for(int l=0; l<c.length; l++) {
			if(c[l]%2 !=0) {
				System.out.println("Odd nos. are "+ c[l]);
			}
		}
		
		// 5. To find greatest and smallest element in an array
		
		System.out.println("------Greatest and Smallest element in an array---------");
		
		int d[]= {200,3,4,-1,9,599};
		int greatest = d[0];
		int smallest = d[0];
		
		for(int m=1; m<d.length; m++) {
			if(greatest < d[m]) {
				greatest = d[m];
			}
			if(d[m]<smallest) {
				smallest = d[m];
			}
		}
		System.out.println("Greatest no. is " + greatest);
		System.out.println("Smallest no. is " + smallest);
		
		
		// 6. To add two matrices
		
		System.out.println("------Addition of Two Matrices---------");
		
		int e[][] = {{4,3}, {5,4}};
		int f[][] = {{3,4}, {4,5}};
		int g[][] = new int[2][2];
		if ((e.length == f.length) && (e[0].length == f[0].length)) {
			for(int n=0; n<e.length; n++) {
				for(int p=0; p<f[n].length; p++) {
					g[n][p] = e[n][p] + f[n][p];
				}
			}
			System.out.println("Addition of e and f matrices");
			for(int n=0; n<g.length; n++) {
				for(int p=0; p<g[n].length; p++) {
					System.out.print(g[n][p] + " ");
				}
				System.out.println();
			}
		}
		else {
			System.out.println("Matrix is not possible");
		}
		sc.close();
	}
}
