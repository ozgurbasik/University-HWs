package LAB05;

public class Vehicle {
    private static double RATE = 0.3495;

    public double calculateInterest(int capital, Person person) {
        //Calculates Interest Fees

        return (capital + creditRiskFee(person.getAge(), capital)) * (1 + RATE);
    }

    public double creditRiskFee(int age, double capital) {

        if (age >= 35 && 60 >= age) {
            return 0;
        } else {
            return  0.01 * capital * (RATE / 12) ;
        }
    }
}
