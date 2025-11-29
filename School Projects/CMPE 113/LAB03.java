import java.util.Scanner;

public class LAB03 {
    public static void main(String[] args)

    {

        Scanner keybord = new Scanner(System.in);

        System.out.println("Please enter a String: ");
        String input_1 = keybord.nextLine();
        // ***********************************************************

        int x = input_1.length();
        System.out.println("Last two characters in your entry is: " + input_1.substring(x - 2, x));

        // ***********************************************************

        System.out.println("Your entry has: " + x + " characters");

        // ***********************************************************

        String up = input_1.toUpperCase();
        System.out.println("The UPPERCASE value of the string you entered is: " + up);

        // ***********************************************************

        String low = input_1.toLowerCase();
        System.out.println("The lowercase value of the string you entered is: " + low);

        // ***********************************************************

        System.out.println("Are they equal? " + up.equalsIgnoreCase(low));

        // ***********************************************************

        System.out.println("Index of character 'a' in your entry is: " + input_1.indexOf("a"));

        // ***********************************************************
        String cnct = input_1.concat("-cmpe113-");
        System.out.println("The strings are concatenated: " + cnct);

        // ***********************************************************
        int y = cnct.length();
        System.out.println("It's length becomes: " + y);
        // ***********************************************************
        int c = input_1.indexOf(" ");
        System.out.println("Your letters before and after space is " + input_1.substring(c - 1, c + 2));

        // ***********************************************************

        System.out.println("Please enter a text with legth of 6 characters: ");
        String input_2 = keybord.nextLine();
        System.out.println("Please enter padding number: ");
        int input_3 = keybord.nextInt();
        // ***************************************************
        char _1 = (char) (input_2.charAt(0) + input_3);
        char _2 = (char) (input_2.charAt(1) + input_3);
        char _3 = (char) (input_2.charAt(2) + input_3);
        char _4 = (char) (input_2.charAt(3) + input_3);
        char _5 = (char) (input_2.charAt(4) + input_3);
        char _6 = (char) (input_2.charAt(5) + input_3);

        System.out.println("Encrypted text is " + _1 + _2 + _3 + _4 + _5 + _6);

    }
}
