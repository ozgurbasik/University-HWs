import java.util.Scanner;

public class LAB07_Q2 {
    public static void main(String[] args) {
        String add = "";
        Scanner kyb = new Scanner(System.in);
        System.out.println(" Enter the number:");
        int in = kyb.nextInt();
        int a = in - 1;
        System.out.println("*");
        for (int i = 1; i < in; i++) {
            System.out.print("* ");
            for (int x = 0; x < 1; x++) {
                add = a + " " + add;
                a--;
                System.out.print(add);

            }
            System.out.println("");
        }

    }
}