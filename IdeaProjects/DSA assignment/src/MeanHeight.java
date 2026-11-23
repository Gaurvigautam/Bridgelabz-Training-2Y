import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array to store heights of 11 players
        double[] heights = new double[11];
        double sum = 0;

        // Take height input from the user
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = sc.nextDouble();
        }

        // Calculate the sum of all heights
        for (int i = 0; i < heights.length; i++) {
            sum = sum + heights[i];
        }

        // Calculate mean height
        double mean = sum / heights.length;

        // Display result
        System.out.println("Mean height of the football team = " + mean);

        sc.close();
    }
}
