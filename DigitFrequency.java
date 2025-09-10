import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input a number
        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        // Convert number to string for digit count
        String numStr = Long.toString(number);
        int length = numStr.length();

        // Array to store digits
        int[] digits = new int[length];

        // Extract digits from number
        long temp = number;
        for (int i = length - 1; i >= 0; i--) {
            digits[i] = (int)(temp % 10);
            temp /= 10;
        }

        // Frequency array for digits 0-9
        int[] frequency = new int[10];

        // Count frequency of each digit
        for (int d : digits) {
            frequency[d]++;
        }

        // Display frequency
        System.out.println("Digit frequencies in number " + number + ":");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " -> " + frequency[i] + " time(s)");
            }
        }

        sc.close();
    }
}
