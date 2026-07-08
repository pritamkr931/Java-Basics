package day4;

public class Student {

	int sid;
	String sname;
	char grade;


	Student(int id, String name, char g) {
		sid=id;
		sname=name;
		grade=g;
	}

	void getValues(int id, String name, char g) {
		sid=id;
		sname=name;
		grade=g;
	}

	void display() {
		System.out.println(sname+ " "+sid+" "+grade);
	}
}
