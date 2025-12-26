package student_management_systemOODP;

public class Student {
	String studentName;
	int studentAge;
	
	public Student(String studentName, int studentAge) {
		this.studentName = studentName;
		this.studentAge = studentAge;
	}
	
	public String getName() {
		return studentName;
	}
	
	public int getAge() {
		return studentAge;
	}
}
