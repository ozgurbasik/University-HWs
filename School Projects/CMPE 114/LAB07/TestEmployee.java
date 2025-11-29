package LAB07;

import java.util.Scanner;

public class TestEmployee {

    public static void main(String[] args) {

        String name;
        double salary;
        long ID;
        Employee emp;

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter employee's first name");
        name = scan.nextLine();
        System.out.println("Employee " + name + ":");
        emp = new Employee(name);
        System.out.println(emp + "dd");

        System.out.println("\nEnter initial salary");

        //b.Read the initial salary for the Employee and create a new Employee
        salary = scan.nextDouble();
        Employee emp1 = new Employee(salary, name);
        System.out.println("Employee " + name + ":");
        System.out.println(emp1);

        //c.Prompt for and read the ID for the Employee and create a new Employee with ID number
        System.out.println("\nEnter employee number");
        ID = scan.nextLong();
        Employee emp2 = new Employee(salary, name, ID);
        System.out.println("Employee " + name + ":");
        System.out.println(emp2);

        System.out.print("\nIncreasing salary by 100 with 2 as bonus, salary is now ");
        emp2.increase(100, 2);
        System.out.println(emp2.getSalary());

        System.out.print("\nDecreasing by 25, salary is now ");
        //e. Decrease by 25 and print the new salary
        emp2.decrease(25);
        System.out.print(emp2.getSalary());
    }
}