import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get a whole number from the user.
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Use the absolute value so negative numbers are also handled.
        number = Math.abs(number);
        int count = 0;

        // Count each digit by removing the last digit.
        if (number == 0) {
            count = 1;
        } else {
            while (number > 0) {
                count++;
                number = number / 10;
            }
        }

        System.out.println("Number of digits: " + count);

        scanner.close();
    }
}

/*
Explanation:
1. Read a number from the user.
2. Repeatedly divide it by 10 to remove its last digit.
3. Increase the counter each time.
4. Zero has one digit, so handle it separately.

Example:
Input: 4582
Output: Number of digits: 4
*/