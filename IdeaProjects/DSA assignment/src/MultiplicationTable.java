import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get user input
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Array to store 10 multiplication results
        int[] multiplicationTable = new int[10];

        // Store multiplication results from 1 to 10
        for (int i = 1; i <= 10; i++) {
            multiplicationTable[i - 1] = number * i;
        }

        // Display the multiplication table
        System.out.println("Multiplication Table:");

        for (int i = 1; i <= 10; i++) {
            System.out.println(
                    number + " * " + i + " = " + multiplicationTable[i - 1]
            );
        }

        sc.close();
    }
}
