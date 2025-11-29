package HW2.Q1;


import java.util.Scanner;

public class Valuefinder {
    public static int getStartingPoint() {
        Scanner s = new Scanner(System.in);
        int input = s.nextInt();
        System.out.println(input);
        s.close();
        return input;
    }
}
