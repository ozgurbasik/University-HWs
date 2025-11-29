package LAB04;

import java.util.Scanner;
public class ColorSorter {
    public static void main(String[] args) {
        String[] Arr1 = {"RED", "BLUE"};
        Scanner scnr = new Scanner(System.in);

        while (true) {
            System.out.println("Please enter a color name:");
            String input = scnr.nextLine().toUpperCase();
            if (input.equalsIgnoreCase("STOP")) {break;}
            int inx = 0;
            while (inx < Arr1.length && input.compareTo(Arr1[inx]) < 0) {
                inx++;
            }
            String[] newStrArr = new String[Arr1.length + 1];
            System.arraycopy(Arr1, 0, newStrArr, 0, inx);
            newStrArr[inx] = input;
            System.arraycopy(Arr1, inx, newStrArr, inx + 1, Arr1.length - inx);
            Arr1 = newStrArr;

            for (int i = 0; i < Arr1.length; i++) {
                System.out.print(Arr1[i]);

                if (i < Arr1.length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        scnr.close();
    }}