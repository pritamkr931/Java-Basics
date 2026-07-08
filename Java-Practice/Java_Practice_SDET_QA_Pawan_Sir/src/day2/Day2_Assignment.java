package day2;

import java.util.Scanner;

public class Day2_Assignment {

	public static void main(String[] args) {

		System.out.println("1. ----------To get a no. from user and print whether it is positive or negative-------");

		Scanner sc = new Scanner(System.in);
		int a= sc.nextInt();

		if(a>0) {
			System.out.println("a is positive no.");
		}
		else if(a<0) {
			System.out.println("a is negative no.");
		}
		else {
			System.out.println("a is zero");
		}

		System.out.println("2. ----------To find greatest of 3 nos.-------");

		int x= sc.nextInt();
		int y= sc.nextInt();
		int z= sc.nextInt();

		if(x>y) {
			if(x>z) {
			System.out.println("x is greatest no.");
			}
			else {
			System.out.println("z is greatest no.");	
			}
		}
		else {
		  if (y>z) {
			System.out.println("y is greatest no.");
		}
		else {
			System.out.println("z is greatest no.");
		}
		}	

		System.out.println("3. ---------To display the multiplication table of 5-------");

		int t=5;
		for(int i=1;i<=10;i++) {
			int res= t*i;
			System.out.println(t + " x " + i + " = " + res);
		}

		System.out.println("4. ---------To count the number of digits of the number-------");

		int n = sc.nextInt();
		int count=0;

		if(n==0) {
			count=1;
		}
		else {
			while(n != 0){
				n=n/10;
				count++;
			}
		}
		System.out.println("Total no. of digits in a number:" + count);
		
		sc.close();
	}

}
