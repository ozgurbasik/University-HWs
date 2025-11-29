package LAB05;

public class Person {
    private String name;
    private String surname;
    private int age;
    private double salary;
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Person(String name, String surname, int age, double salary) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.salary = salary;
    }

    public static void main(String[] args) {
        Person person1 = new Person("Ali", "Irmak", 36, 5000);
        Person person2 = new Person("Veli", "Kaya", 61, 3500);
        person1.applyForLoan(person1, 100000, 6, "CreditCard");
        person1.applyForLoan(person1, 10000, 6, "CreditCard");
        person2.applyForLoan(person2, 50000, 12, "Vehicle");
        person2.applyForLoan(person2, 50000, 24, "Vehicle");
        person1.applyForLoan(person2, 50000, 12, "Personal");
        person1.applyForLoan(person2, 50000, 24, "Personal");
    }



    public void printCreditResult(Boolean b, int capital, Person person, double installment, int month, String loanType){
    if(b == true){
        System.out.println("Congratulations "+person.getName()+" "+person.getSurname()+"!");
        System.out.println("Your CreditCard credit application: "+capital+" has been accepted!");
        System.out.println("Your monthly payment will be: 1934.1666666666663 x 6 ");
        System.out.println("Repayment costs = 11604.999999999998 ");
    } else if (b == false) {
        System.out.println("We are sorry "+person.getName()+" "+person.getSurname()+"!");
        System.out.println("Your CreditCard credit application "+capital+" has been rejected because your salary is lower than the installments!");
        System.out.println("Your salary: "+salary+" < "+installment);
    }
    else{
        System.out.println("bi boklar oldu");
    }
        System.out.println("");
    } // Prints all results
    public void applyForLoan(Person p, int capital, int month, String loanType){
        if(loanType.equalsIgnoreCase("Personal")){
            Personal a = new Personal();
            if(salary < capital ){
                printCreditResult(false,capital,p,a.calculateInterest(capital,p),month,loanType);
            }
            else{
                printCreditResult(true,capital,p,a.calculateInterest(capital,p),month,loanType);
            }
        } else if (loanType.equalsIgnoreCase("Vehicle")) {
            Vehicle a = new Vehicle();
            if(salary < capital ){
                printCreditResult(false,capital,p,a.calculateInterest(capital,p),month,loanType);
            }
            else{
                printCreditResult(true,capital,p,a.calculateInterest(capital,p),month,loanType);
            }
        } else if (loanType.equalsIgnoreCase("CreditCard")) {
            CreditCard a = new CreditCard();
            if(salary < capital ){
                printCreditResult(false,capital,p,a.calculateInterest(capital,p),month,loanType);
            }
            else{
                printCreditResult(true,capital,p,a.calculateInterest(capital,p),month,loanType);
            }
        }

    } // Decision module for the loan applications
}

