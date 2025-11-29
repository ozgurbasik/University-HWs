import java.util.Scanner;

public class LAB07_Q1 {
    public static void main(String[] args) {
        Scanner kyb = new Scanner(System.in);
        System.out.println("Enter the class size:");
        int in = kyb.nextInt();
        int failed = 0;
        int grade = 0;
        int average = 0;
        for (int i = 1; i <= in; i++) {
            do {
                System.out.println("Enter the grade between 0 and 100 for student " + i + ":");
                grade = kyb.nextInt();
                if (!(0 <= grade && grade <= 100)) {
                    System.out.println("Grade is out of range, please enter again:");
                    grade = kyb.nextInt();
                }
            } while (!(0 <= grade && grade <= 100));
            if (grade < 55) {
                failed += 1;
            }
            average += grade;
        }
        System.out.println("Average of grades is: " + ((double) average / (double) in));
        System.out.println("Number of failed students are: " + failed);
    }
}