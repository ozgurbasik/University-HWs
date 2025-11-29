package LAB05;

public class Personal {
    private static double RATE = 0.3995;

    public double calculateInterest(int capital, Person person) {
        //Calculates Interest Fees

        return (capital + creditRiskFee(person.getAge(), capital)) * (1 + RATE);
    }

    public double creditRiskFee(int age, double capital) {

        if (age > 55) {
            return (age - 55) * 0.02 * capital * (RATE / 12);
        } else {
            return 0;
        }
    }


}
