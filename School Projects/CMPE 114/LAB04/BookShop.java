package LAB04;

import java.util.Scanner;
public class BookShop {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of books:");
        int a = scanner.nextInt();
        int b [] = new int [a*3];

        for(int i=0;i<a;i++){
            System.out.println("Book name:");
            String namer = scanner.next();
            System.out.println("Authored:");
            String depar = scanner.next();
            System.out.println("Piece:");
            int cn = scanner.nextInt();
            System.out.println("Price:");
            int prc = scanner.nextInt();
        }

        Book warAndPeace = new Book("WarandPeace", "Tolstoy", 0, 10.0);
        warAndPeace.addBook(20);

        Book harryPotter = new Book("HarryPotter", "J.K.Rowling", 0, 12.0);
        harryPotter.addBook(10);

        Book deceptionPoint = new Book("DeceptionPoint", "DanBrown", 0, 20.0);
        deceptionPoint.addBook(2);

        warAndPeace.addBook(5);
        harryPotter.dropBook(2);


        System.out.println("New Book Number: "+warAndPeace.getPiece());
        System.out.println("New Book Number: "+harryPotter.getPiece());
        System.out.println(warAndPeace.toString());
        System.out.println(harryPotter.toString());
        System.out.println(deceptionPoint.toString());



    }
}
