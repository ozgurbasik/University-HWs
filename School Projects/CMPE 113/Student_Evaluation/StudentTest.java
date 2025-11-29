package Student_Evaluation;

import Student_Evaluation.Student;

public class StudentTest {
	public static void main(String[] args) {
		Student ceng = new Student();
		Student econ = new Student();

		ceng.studentID = 12345;
		ceng.name = "Ada";
		ceng.yearsOfStudy = 4;
		ceng.gpa = 3.7;
		ceng.hasScholarship = true;
		ceng.printInformation();
		ceng.predictFutureSalary(1);

		econ.readInformation();
		econ.printInformation();
		econ.predictFutureSalary(0);

	}

}
