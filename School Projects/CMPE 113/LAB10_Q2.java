import java.util.Scanner;

public class LAB10_Q2 {
    public int width;
    public int length;
    public int heigth;
    public int space;

    public void init(int w, int h, int l) {
        width = w;
        heigth = h;
        length = l;
    }

    void print() {
        space = width * heigth * length;
        System.out.println("The volume of box: " + space);
        if (width == heigth && heigth == length) {
            System.out.println("It's a Cube");
        } else {
            System.out.println("It's a Cuboid");
        }
    }

    public static void main(String[] args) {
        LAB10_Q2 b1 = new LAB10_Q2();
        System.out.print("Enter box dimensions: ");
        Scanner sc = new Scanner(System.in);
        int w, h, l;
        w = sc.nextInt();
        h = sc.nextInt();
        l = sc.nextInt();

        b1.init(w, h, l);

        b1.print();
    }
}
