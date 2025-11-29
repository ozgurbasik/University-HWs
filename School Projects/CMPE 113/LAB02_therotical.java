
class LAB02_therotical {
    public static void main(String[] args) {
        int k = 5; // k = 5
        k--; // k = 4
        ++k; // k = 5
        System.out.println("k: " + k); // k = 5
        System.out.println("k: " + (--k)); // decrese k by 1 and print k = 4
        System.out.println("k: " + (k++)); // print k = 4 and increse k by 1

        int x = 14; // x = 14
        int y = x++; // y = 14 x = 15

        System.out.println("x: " + x + " y: " + y); // x = 15 y = 14
        int z = (x++) + (--y); // z = (x=15) + (y=13) | x = 16 | y = 13
        System.out.println("z: " + z); // z= 28
        System.out.println("x: " + x); // x = 16
        System.out.println("y: " + y); // y = 13

        // x++ means use x for the operation than increase x by 1
        // --y means decrese y by 1 and use y for operation

        int a = 10;
        double b = 3;
        int c;
        // c = (a / b); error can not be writen as int format
        double h = a / 3;
        System.out.println(h); // output: 3 because a is int

    }
}
