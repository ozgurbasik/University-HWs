package LAB09.Q1;

import java.util.Scanner;

class PalindromeString {
	public static void main(String[] args) {
		Scanner k = new Scanner(System.in);
		System.out.println("Please enter a string:");
		String input = k.nextLine();

		try {
			noSymbol(input);
			writingPalindrome(input);
		} catch (LAB09.Q1.IllegalArgumentException a) {
			System.out.println(a.getMessage());
		}}
	public static void writingPalindrome(String input) {
		if (isPalindrome(input))
			System.out.println(input + " is a palindrome");
		else
			System.out.println(input + " is not a palindrome");}
	public static boolean isPalindrome(String msg) {
		if (msg.length() <= 1)
			return true;
		else if (msg.charAt(0) != msg.charAt(msg.length() - 1))
			return false;
		else
			return isPalindrome(msg.substring(1, msg.length() - 1));}
	public static void noSymbol(String input) throws LAB09.Q1.IllegalArgumentException {
		if (input.matches(".*[^a-zA-Z].*")) {
			throw new LAB09.Q1.IllegalArgumentException("The string contains symbols");}}
}
