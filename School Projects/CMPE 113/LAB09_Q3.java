import java.util.Scanner;
import java.util.Arrays;;;

public class LAB09_Q3 {
    public static void main(String[] args) {
        Scanner kyb = new Scanner(System.in);
        int[] arr1 = new int[5];
        int[] arr2 = new int[5];
        int[] comb = new int[10];
        System.out.println("Enter first array in ascending order: ");
        for (int i = 0; i < 5; i++) {
            int element = kyb.nextInt();
            arr1[i] = element;
        }
        System.out.println("Enter second array in ascending order: ");
        for (int i = 0; i < 5; i++) {
            int element = kyb.nextInt();
            arr2[i] = element;
        }
        for (int i = 0; i < 10; i++) {
            if (i <= 4) {
                comb[i] = arr1[i];
            }
            if (5 <= i) {
                comb[i] = arr2[i - 5];
            }
        }
        Arrays.sort(comb);
        for (int i = 0; i < 10; i++) {
            System.out.print(comb[i] + " ");

        }
    }
}
