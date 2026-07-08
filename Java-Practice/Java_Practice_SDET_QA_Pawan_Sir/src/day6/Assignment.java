package day6;

class Teacher
{
	String designation = "Teacher";
	String collegeName = "Beginnersbook";
	
	void does() 
	{
		System.out.println("Teaching");
		
	}
}

class ComputerTeacher extends Teacher
{
	void does() 
	{
		super.does();
		System.out.println("Computer Teaching");
		
	}
}
public class Assignment {

	public static void main(String[] args) {
		ComputerTeacher ct = new ComputerTeacher();
		
		System.out.println(ct.designation);
		System.out.println(ct.collegeName);
		ct.does();

	}

}
