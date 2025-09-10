import java.util.Scanner;

public class BMICalculator2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();

        // [i][0] = weight, [i][1] = height, [i][2] = BMI
        double[][] personData = new double[n][3];
        String[] weightStatus = new String[n];

        // Input
        for (int i = 0; i < n; i++) {
            System.out.println("\nPerson " + (i + 1) + ":");
            double weight, height;

            // validation
            while (true) {
                System.out.print("Enter weight (kg): ");
                weight = sc.nextDouble();
                System.out.print("Enter height (m): ");
                height = sc.nextDouble();
                if (weight > 0 && height > 0) break;
                System.out.println("Invalid input! Weight and height must be positive. Try again.");
            }

            personData[i][0] = weight;
            personData[i][1] = height;
            personData[i][2] = weight / (height * height);

            // Status determination
            double bmi = personData[i][2];
            if (bmi <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Output
        System.out.println("\n--- BMI Report (2D Array) ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Person " + (i + 1) +
                    " -> Weight: " + personData[i][0] +
                    " kg, Height: " + personData[i][1] +
                    " m, BMI: " + String.format("%.2f", personData[i][2]) +
                    ", Status: " + weightStatus[i]);
        }

        sc.close();
    }
}
