package LAB09;

import java.util.Scanner;

public class GCDRecursive {
    public static int findingGCD(int a, int b) {
        if (b == 0) {return a;}
        else {return findingGCD(b, a % b);}}
    public static int findingGCD(int[] numbers, int startIndex, int endIndex) {
        if (startIndex == endIndex) {
            return numbers[startIndex];}
        else {int midIndex = (startIndex + endIndex) / 2;
            int left = findingGCD(numbers, startIndex, midIndex);
            int right = findingGCD(numbers, midIndex + 1, endIndex);
            return findingGCD(left, right);}}

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the integers: ");

        try {
            String input = scanner.nextLine();
            String[] tokens = input.split(" ");
            int[] numbers = new int[tokens.length];

            for (int i = 0; i < tokens.length; i++) {
                numbers[i] = Integer.parseInt(tokens[i]);}

            int gcd = findingGCD(numbers, 0, numbers.length - 1);
            System.out.println("Output: " + gcd);}
            catch (NumberFormatException e) {throw new RuntimeException("This is not a number");}
    }
}