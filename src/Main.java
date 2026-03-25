import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        if (isPalindrome(input)) {
            System.out.println("\"" + input + "\" is a palindrome.");
        } else {
            System.out.println("\"" + input + "\" is not a palindrome.");
        }

        scanner.close();
    }

    public static boolean isPalindrome(String s) {
        // Base case: if the string has 0 or 1 character, it's a palindrome
        if (s.length() <= 1) {
            return true;
        }
        // Check first and last characters
        if (s.charAt(0) != s.charAt(s.length() - 1)) {
            return false;
        }
        // Recursive case: check the substring excluding first and last characters
        return isPalindrome(s.substring(1, s.length() - 1));
    }
}