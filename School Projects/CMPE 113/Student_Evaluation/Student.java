package Student_Evaluation;

import java.util.Scanner;

public class Student {

    static String department;
    static int studentID;
    static String name;
    static int yearsOfStudy;
    static double gpa;
    static boolean hasScholarship;

    public static void readInformation() {
        // System.out.println("Enter information of second student:");
        Scanner a = new Scanner(System.in);

        System.out.println("Student_Evaluation.Student ID:");
        studentID = a.nextInt();
        System.out.println("Name: ");
        name = a.next();
        System.out.println("Years of study:");
        yearsOfStudy = a.nextInt();
        System.out.println("GPA: ");
        gpa = a.nextDouble();
        System.out.println("Scholarship (Yes/No):");
        if (a.next().equalsIgnoreCase("yes"))
            hasScholarship = true;
        else if (a.next().equalsIgnoreCase("no"))
            hasScholarship = false;
    }

    public static void predictFutureSalary(int a) {
        int s_effect = 0;
        if (hasScholarship == true) {
            s_effect = 300;
        } else if (hasScholarship == false) {
            s_effect = -1000;
        }
        if (a == 1) {
            // Turkey
            System.out.println("This student may get " + ((gpa * 1000) - (yearsOfStudy * 100) + s_effect)
                    + " as salary in Turkey");
        } else if (a == 0) {
            // Abroad
            System.out.println(
                    "This student may get " + ((gpa * 10000) - (yearsOfStudy * 100) + s_effect) + " as salary abroad");

        }
    }

    public static void printInformation() {
        String ss = "";
        String year = "";
        if (hasScholarship == true) {
            ss = "with Scholarship";
        } else if (hasScholarship == false) {
            ss = "without scholarsip";
        }
        if (yearsOfStudy == 1) {
            year = "st";
        }
        if (yearsOfStudy == 2) {
            year = "nd";
        }
        if (yearsOfStudy == 3) {
            year = "rd";
        }
        if (yearsOfStudy == 4) {
            year = "th";
        }
        System.out.println(name + " whose student ID is " + studentID + ", is studiying " + yearsOfStudy + year
                + "the year at the \"" + department + "\" department " + ss + ". " + name + " has a GPA of " + gpa);
    }
}
