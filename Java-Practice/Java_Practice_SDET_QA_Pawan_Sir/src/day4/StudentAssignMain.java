package day4;

public class StudentAssignMain {

	public static void main(String[] args) {
		
		StudentAssig Stu1 = new StudentAssig();
		StudentAssig Stu2 = new StudentAssig();
		
		Stu1.SID= 1;
		Stu1.Sname= "Alex";
		Stu1.Sub1= 84.5;
		Stu1.Sub2= 96.5;
		Stu1.Sub3= 60;
		
		Stu1.getStuData();
		Stu1.getStuMarks();
		Stu1.totalMarks();

		Stu2.SID= 3;
		Stu2.Sname= "Pilex";
		Stu2.Sub1= 58;
		Stu2.Sub2= 56;
		Stu2.Sub3= 66;
		
		Stu2.getStuData();
		Stu2.getStuMarks();
		Stu2.totalMarks();
	}

}
