package day4;

public class Employee {
	
	int eid;
	String Name;
	double salary;
	String job;
	int deptno;
	
	void display() {
		System.out.println(eid);
		System.out.println(Name);
		System.out.println(salary);
		System.out.println(job);
		System.out.println(deptno);
	}
	
	//main() method is present in same class
//	public static void main(String args[]) {
//		Employee emp1 = new Employee();
//		Employee emp2 = new Employee();
//		
//		emp1.eid = 101;
//		emp1.Name =	 "Amit";
//		emp1.salary = 50450.70;
//		emp1.job = "Engineer";
//		emp1.deptno = 10;
//		
//		System.out.println("Employee 1 details:");
//		emp1.display();
//
//		System.out.println();
//
//		emp2.eid = 105;
//		emp2.Name =	 "Aman";
//		emp2.salary = 49050.30;
//		emp2.job = "Manager";
//		emp2.deptno = 20;
//		
//		System.out.println("Employee 2 details:");
//		emp2.display();
//	}
	
}
