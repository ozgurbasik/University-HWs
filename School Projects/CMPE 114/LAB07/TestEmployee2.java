package LAB07;


import java.util.Scanner;

public class TestEmployee2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name for the first employee:");
        String name = sc.nextLine();

        Employee emp = new Employee(100,name,1000);
        System.out.println("First Employee");
        System.out.println(emp);

        System.out.println("Enter name for the second employee:");
        String name2 = sc.nextLine();
        Employee emp2 = new Employee(100,name2,1100);
        System.out.println("Second Employee");
        System.out.println(emp2);

        System.out.println("Enter name for the third employee:");
        String name3 = sc.nextLine();
        Employee emp3 = new Employee(100,name3,1500);
        System.out.println("Third Employee");
        System.out.println(emp3);

        System.out.println("Trying to consolidate second and third employees.");
        System.out.println(Employee.consolidate(emp2,emp3));
    }
}
