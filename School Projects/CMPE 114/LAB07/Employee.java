package LAB07;


import java.util.Random;


public class Employee {
    private double salary;
    private String name;
    private long ID;
    Random rand = new Random();

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public Employee(double salary, String name, long ID) {
        this.salary = salary;
        this.name = name;
        this.ID = ID;
    }

    public Employee(double salary, String name) {
        this.salary = salary;
        this.name = name;
        this.ID = (long) rand.nextInt(999999997) + 1;
    }

    public Employee(String name) {
        this.name = name;
        this.salary = 0;
        this.ID = (long) rand.nextInt(999999997) + 1;
    }

    public void decrease(double amount) {
        if (salary >= amount)
            salary -= amount;
        else
            System.out.println("Insufficient salary");
    }

    public void increase(double amount) {
        salary += amount;
    }

    public void increase(double amount, double bonus) {
        salary += amount + bonus;
    }


    public double getSalary() {
        return salary;
    }


    public String toString() {
        return "Name: " + name + "\nEmployee #: " + ID +
                "\nSalary: " + salary;
    }

    public static Employee consolidate(Employee emp1, Employee emp2) {
        if ((emp1.ID != emp2.ID) && (emp1.name.equalsIgnoreCase(emp2.name))) {
            Employee empNew = new Employee(emp1.name);
            if (emp1.salary > emp2.salary)
                empNew.setSalary(emp1.getSalary());
            else
                empNew.setSalary(emp2.getSalary());
            if (emp1.getID() < emp2.ID)
                empNew.setID(emp1.getID());
            else
                empNew.setID(emp2.getID());

            System.out.println("Result employee is");
            System.out.println(empNew);
            return empNew;
        } else {
            System.out.println("Sorry, employees with different names cannot be consolidated.");
            return null;
        }
    }
}
