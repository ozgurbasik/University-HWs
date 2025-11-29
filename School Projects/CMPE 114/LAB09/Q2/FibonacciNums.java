package LAB09.Q2;

import java.util.Scanner;

public class FibonacciNums {
    static int input;

    static Integer[] arr;
    public static void SetInput(int a){
        input = a;
    }

    public static void writingFibonacci() {
    itsaFibo();
    System.out.print("0, 1, 1, ");
    int len = arr.length;
    for (int i = 0 ; i < len ; i++){
        System.out.print(arr[i] + ", ");
    }}
    public static Integer[] itsaFibo() {
        int e1 = 1;
        int e2 = 1;
        int hold_val = 0;
        int arr_index = 0;
        arr = new Integer[input - 3];

        for (int a = input; a > 3 ; a--) {

            hold_val = e1 + e2;
            e1 = e2;
            e2 = hold_val;
            arr[arr_index] = hold_val;
            arr_index++;}
        return arr;
    }
    public static void main (String[] Args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Please enter a number:");
        int input = in.nextInt();
        SetInput(input);
        writingFibonacci();
    }
}