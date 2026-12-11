import java.util.Scanner;

public class NumberPalindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read a number from the user.
        System.out.print("Enter a non-negative number: ");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
        } else {
            int originalNumber = number;
            int reversedNumber = 0;

            // Reverse the digits of the number.
            while (number > 0) {
                int digit = number % 10;
                reversedNumber = reversedNumber * 10 + digit;
                number = number / 10;
            }

            // A palindrome remains the same when reversed.
            if (originalNumber == reversedNumber) {
                System.out.println(originalNumber + " is a palindrome.");
            } else {
                System.out.println(originalNumber + " is not a palindrome.");
            }
        }

        scanner.close();
    }
}

/*
Explanation:
1. Keep a copy of the original number.
2. Use % 10 to get the last digit.
3. Use / 10 to remove the last digit.
4. Compare the reversed number with the original number.

Example:
Input: 121
Output: 121 is a palindrome.
*/