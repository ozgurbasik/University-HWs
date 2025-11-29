package LAB04;
public class Book {

    private String name;
    private String authored;
    private int piece;
    private double price;

    public Book(String name, String authored, int piece, double price) {
        this.name = name;
        this.authored = authored;
        this.setPiece(piece);
        this.price = price;
    }

    public int dropBook(int num) {
        if (getPiece() >= num) {
            setPiece(getPiece() - num);
            return num;
        }
        else {
            int dropped = getPiece();
            setPiece(0);
            return dropped;
        }
    }

    public int addBook(int num) {
        setPiece(getPiece() + num);
        return getPiece();
    }

    public void changePrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "There are " + getPiece() + " of the $" + price + " book, called " + name + " and the author is " + authored;
    }

    public void setPiece(int piece) {
        this.piece = piece;
    }

    public int getPiece() {
        return piece;
    }




}