public class LAB01 {

    public static void main(String[] args) {
        // V= p * r**2 * h
        double r, h;
        r = 2.5;
        h = 9.4;
        final double p = 3.14;
        double volume_function = (p * r * r * h);
        System.out.println("If the radius is 2.5 and the height is 9.4 then:");
        System.out.println("The volume of the cylinder is " + volume_function);

    }

}
