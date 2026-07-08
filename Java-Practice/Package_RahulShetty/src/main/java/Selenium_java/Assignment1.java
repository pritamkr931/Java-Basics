package Selenium_java;

public class Assignment1 {

	public static void main(String[] args) {
		//Array creation with size 5
        double numbers[] = {3.4, 6, 9.2, 5, 2};
    
        //Printing first and last element from array
        System.out.println("First element of array: " + numbers[0]);
        System.out.println("Last element of array: " + numbers[numbers.length-1]);
        
        System.out.println("Array:");
        for(int i=0; i< numbers.length; i++)
        {
            System.out.println(numbers[i]);
        }
        
        //Reverse of array
        System.out.println("Reverse of array:");
        
        for(int i = numbers.length-1; i>=0; i--)
        {
            System.out.println(numbers[i]);
        }
        
        System.out.println("Total number of elements within the numbers array:");
        System.out.println(numbers.length);

	}

}
