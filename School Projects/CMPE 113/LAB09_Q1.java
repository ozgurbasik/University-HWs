import java.util.Scanner;

public class LAB09_Q1 {

    public static void main(String[] args) {
        Scanner kyb = new Scanner(System.in);
        int x_vector = 0, y_vector = 0;
        int size = 1;
        while (size > 0) {
            System.out.println("Size of vector:");
            size = kyb.nextInt();
            int[] ans = new int[size];
            int xarr[] = new int[size];
            int yarr[] = new int[size];
            if (size == 0) {
                System.out.println("Bye!");
                System.exit(0);
            }
            System.out.println("First vector (x):");

            for (int i = 0; i < size; i++) {
                x_vector = kyb.nextInt();
                xarr[i] = x_vector;

            }
            System.out.println("Second vector (x):");

            for (int i = 0; i < size; i++) {
                y_vector = kyb.nextInt();
                yarr[i] = y_vector;

            }
            System.out.print("Result: [");
            for (int a = 0; a < size - 1; a++) {

                System.out.print((2 * xarr[a]) + (3 * yarr[a]) + " ");
            }
            System.out.print((2 * xarr[xarr.length - 1]) + (3 * yarr[yarr.length - 1]));

            System.out.print("]");
            System.out.println("");

        }
    }
}
