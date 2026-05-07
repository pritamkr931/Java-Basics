package day2;

public class Class_Ex_Conditional_stat {
	
	public static void main(String[] args) {
	
	//Largest of two number
	int a=10;
	int b=20;
	
	if(a>b) {
		System.out.println("a is greater than b");
	}
	else {
		System.out.println("a is smaller than b");
	}
	
	//Nested if_else to find the day using number
	int day = 4;
	
	if(day==1) {
		System.out.println("Sunday");
	}
	else if(day==2){
		System.out.println("Monday");
	}
	else if(day==3){
		System.out.println("Tuesday");
	}
	else if(day==4){
		System.out.println("Wednesday");
	}
	else if(day==5){
		System.out.println("Thursday");
	}
	else if(day==6){
		System.out.println("Friday");
	}
	else if(day==7){
		System.out.println("Saturday");
	}
	else {
		System.out.println("Invalid week number");
	}
	
	//Switch condition to find the day using number
	int d=1;
	switch(d) {
	case 1: System.out.println("Sunday"); 
			break;
	case 2: System.out.println("Monday"); 
			break;
	case 3: System.out.println("Tuesday"); 
			break;		
	case 4: System.out.println("Wednesday"); 
			break;
	case 5: System.out.println("Thursday"); 
			break;
	case 6: System.out.println("Friday"); 
			break;
	case 7: System.out.println("Saturday"); 
			break;
	default: System.out.println("Invalid week number");		
	}
  }
	
}
