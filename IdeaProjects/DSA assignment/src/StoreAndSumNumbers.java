import java.util.Scanner;

public class StoreAndSumNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        // Infinite while loop
        while (true) {

            // Check if array is full
            if (index == 10) {
                break;
            }

            System.out.print("Enter a positive number: ");
            double number = sc.nextDouble();

            // Stop if user enters 0 or a negative number
            if (number <= 0) {
                break;
            }

            // Store number in array
            numbers[index] = number;
            index++;
        }

        // Display numbers and calculate total
        System.out.println("\nEntered Numbers:");

        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }

        // Display total
        System.out.println("\nSum of all numbers = " + total);

        sc.close();
    }
}
