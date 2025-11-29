import java.util.Scanner;

public class LAB02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter integer x: ");
        int x = input.nextInt();
        System.out.println("Enter integer y: ");
        int y = input.nextInt();
        System.out.println("Enter integer z: ");
        int z = input.nextInt();

        double f = ((double) (x - y) / (double) (x + y)) + (3 * x * y);
        double g = ((double) ((x * x) - (y * y)) / (double) (x + z))
                + ((double) ((x * x) + (z * z)) / (double) (y - z));

        System.out.println("f(" + x + "," + y + ") = " + Math.round(f));
        System.out.println("g(" + x + "," + y + "," + z + ") = " + Math.round(g));

    }

}
