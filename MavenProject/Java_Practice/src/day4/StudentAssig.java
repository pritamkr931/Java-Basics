package day4;

public class StudentAssig {
	int SID;
	String Sname;
	double Sub1, Sub2, Sub3;
	
	void getStuData() 
	{
		System.out.println(SID);
		System.out.println(Sname);
	}
	
	void getStuMarks()
	{
		System.out.println("Sub1: "+ Sub1);
		System.out.println("Sub2: "+ Sub2);
		System.out.println("Sub3: "+ Sub3);
	}
	
	void totalMarks()
	{
		System.out.println("Total marks: "+(Sub1+Sub2+Sub3));
	}
}
