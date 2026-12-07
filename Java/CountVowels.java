import java.util.Scanner;

public class CountVowels {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user to enter a word or sentence.
        System.out.print("Enter a word or sentence: ");
        String text = scanner.nextLine();

        int vowelCount = 0;

        // Check each character and count vowels.
        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                vowelCount++;
            }
        }

        System.out.println("Number of vowels: " + vowelCount);

        scanner.close();
    }
}

/*
Explanation:
1. Read a word or sentence from the user.
2. Visit each character using a for loop.
3. Convert the character to lowercase.
4. If it is a, e, i, o, or u, increase the count.
5. Display the total number of vowels.

Example:
Input: Hello World
Output: Number of vowels: 3
*/
