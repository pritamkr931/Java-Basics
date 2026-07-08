package Selenium_java;

public class CoreJavaBrushUp1 {

	public static void main(String[] args) {
		 int arr[] = new int[5];
		
		arr[0]= 3;
		arr[1]= 4;
		arr[2]= 5;
		arr[3]= 6;
		arr[4]= 7;
		// arr[5]= 8;  
		System.out.println(arr[4]);
		// System.out.println(arr[5]);  //output-  ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
		int arr2[]= {34,55,17,9,19,30,405};
		
		for(int a: arr2) //Enhanced for Loop
		{
			System.out.println(a);
		}
		
		//Check if array contains multiple of 2 or not.
		for(int ar: arr2)
		{
			if((ar % 2) == 0 )
			{
				System.out.println("array contains multiple of 2 elements");
				break;
			}
			
			else
			{
				System.out.println("array doesn't contains multiple of 2 elements");
			}
		}
		
		String str[] = {"Name", "Address", "State"};
		
		// Check if String array contains 'Name' string or not
		for(String s:str)
		{
			if(s == "Name")
			{
				System.out.println(s + " found");
			}
		}
		
	}

}
