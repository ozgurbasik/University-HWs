import java.util.Scanner;

public class LAB09_Q2 {
    public static void main(String[] args) {
        int check = 0;
        Scanner kyb = new Scanner(System.in);
        System.out.println("Please enter the capacity of the array:");
        int size = kyb.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.println("Please enter the element " + (i + 1) + " of the array:");
            int element = kyb.nextInt();
            arr[i] = element;
        }
        for (int a = 0; a < size; a++) {
            if (arr[size - 1 - a] == arr[a]) {
                check++;
            }
        }
        if (size == check) {
            System.out.println("This array is a Palindrome.");
        } else {
            System.out.println("This array is not a Palindrome.");
        }
    }
}
