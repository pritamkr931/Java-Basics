package day4;

public class StudentMain {

	public static void main(String[] args) {
		
		//Student s1 = new Student();
		
		//1. Assign values by using reference variable:
		/*s1.sid= 1001;
		s1.sname= "John";
		s1.grade= 'D';*/
		
		//2. Assign values by using method:
//		s1.getValues(1001, "John", 'D');
		
		//3. Assign values by using Constructor:
		Student s1 = new Student(1001,"John",'A');
		
		s1.display();

	}

}
