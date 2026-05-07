package day2;

public class Class_Ex_Loop_stat {

	public static void main(String[] args) {
		//while loop to print 1 to 10 in ascending order
		int i =1;

		while(i<=10) {
			System.out.println(i);
			i++;
		}

		System.out.println("----------print 1 to 10 in descending order-------------");

		//while loop to print 1 to 10 in ascending order
		int i1 =10;

		while(i1>=1) {
			System.out.println(i1);
			i1--;
		}

		System.out.println("----------even numbers between 1 to 10 using if condition--------------");

		// even numbers between 1 to 10
		int j=1;
		while(j<=10) {
			if(j%2==0) {
				System.out.println(j);
			}
			j++;
		}

		System.out.println("----------even numbers between 1 to 10--------------");

		int k=2;
		while(k<=10) {
			System.out.println(k);
			k+=2;
		}

		System.out.println("----------odd numbers between 1 to 10 using if condition--------------");

		// odd numbers between 1 to 10
		int l=1;
		while(l<=10) {
			if(l%2!=0) {
				System.out.println(l);
			}
			l++;
		}

		System.out.println("----------odd numbers between 1 to 10--------------");

		int m=1;
		while(m<=10) {
			System.out.println(m);
			m+=2;
		}
		
		Do_while();
	}
	
	public static void Do_while(){
		
		int i =1;

		do {
			System.out.println(i);
			i++;
		}
		while(i<=10);
	
	}
	

}
