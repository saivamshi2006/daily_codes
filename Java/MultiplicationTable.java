import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user which number's table they want to see.
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Print the multiplication table from 1 to 10.
        System.out.println("Multiplication table of " + number + ":");

        for (int i = 1; i <= 10; i++) {
            int result = number * i;
            System.out.println(number + " x " + i + " = " + result);
        }

        scanner.close();
    }
}

/*
Explanation:
1. Scanner reads a number from the keyboard.
2. The for loop runs from 1 through 10.
3. Each time, the program multiplies the input number by the loop value.
4. The result is printed as one row of the multiplication table.

Example:
Enter a number: 5
Multiplication table of 5:
5 x 1 = 5
...
5 x 10 = 50
*/
