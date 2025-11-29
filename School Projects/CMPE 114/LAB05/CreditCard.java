package LAB05;

public class CreditCard {
    private static double  RATE =  0.3105;

    public double calculateInterest(int capital, Person person) {
        //Calculates Interest Fees

        return (capital + creditRiskFee(person.getAge(), capital)) * (1 + RATE);
    }

    public double creditRiskFee(int age, double capital) {

        if (age > 50) {
            return (age - 50) * 0.01 * capital * (RATE / 12);
        } else {
            return 0;
        }
    }
}
