package student_management_systemOODP;

public class GradeCalculator {
	public double calcAverage(int[] grades) {
		int sum = 0;
		for (int grade : grades) {
			sum += grade;
		}
		return (double) sum / grades.length;
	}
}
