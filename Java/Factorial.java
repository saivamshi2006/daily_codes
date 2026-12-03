import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative number: ");
        int number = sc.nextInt();

        // Factorial is the product of all positive numbers up to the given number.
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long factorial = 1;

            // Multiply factorial by each number from 1 to the input.
            for (int i = 1; i <= number; i++) {
                factorial = factorial * i;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        }

        sc.close();
    }
}

/*
 * Example:
 * Input: 5
 * Output: Factorial of 5 is 120
 *
 * The factorial of 0 is 1.
 */
