import java.util.Scanner;

public class LAB10_Q1 {
    public double real;
    public double image;

    public void init(double r, double im) {
        real = r;
        image = im;
    }

    void print() {
        System.out.println("The complex number is: " + real + "+" + image + "i");
    }

    public static void main(String[] args) {
        LAB10_Q1 b1 = new LAB10_Q1();
        System.out.print("Enter a complex number: ");
        Scanner sc = new Scanner(System.in);
        double r, im;
        r = sc.nextDouble();
        im = sc.nextDouble();
        b1.init(r, im);
        b1.print();
    }
}