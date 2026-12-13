/* Student Name: Evian Aya G. Semana
   Course: BSIT
   Activity: 2 Dimensional Array
   Exercise: Exercise 1
   Description: It collects user input for a 2D array, calculates the sum of each row and column,
   and displays the results along with the diagonal sums.
*/
import java.util.Scanner;

public class TwoDim {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        char again;

        // Runs at least once and repeats while the user answers Y
        do {
            // Declare and create the 3x3 array
            int[][] numbers = new int[3][3];

            // Arrays that hold the sum of each row and each column
            int[] rowSum = new int[3];
            int[] columnSum = new int[3];

            // Variables for the two diagonal sums
            int diagonalSum1 = 0;
            int diagonalSum2 = 0;

            System.out.println("Enter 9 elements:");

            // Outer loop = rows (i), inner loop = columns (j)
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    numbers[i][j] = sc.nextInt();
                }
            }

            // Add all the elements going across each row
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    rowSum[i] += numbers[i][j];
                }
            }

            // The outer loop is now the column, so we add going downward
            for (int j = 0; j < 3; j++) {
                for (int i = 0; i < 3; i++) {
                    columnSum[j] += numbers[i][j];
                }
            }

            for (int i = 0; i < 3; i++) {
                diagonalSum1 += numbers[i][i];       
                diagonalSum2 += numbers[i][2 - i];  
            }

            System.out.println("\nHere are the Numbers and the required outputs:\n");
            System.out.printf("%-12s%n", "Row Sum");

            // Display each row of the array followed by its row sum
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.printf("%8d", numbers[i][j]);
                }

                System.out.printf("%12d%n", rowSum[i]);
            }

            // Display the column sums
            System.out.print("\nColumn sum: ");

            for (int j = 0; j < 3; j++) {
                System.out.printf("%8d", columnSum[j]);
            }

            // Display the diagonal sums
            System.out.println("\n\nDiagonal sum 1: " + diagonalSum1);
            System.out.println("Diagonal sum 2: " + diagonalSum2);

            System.out.print("\nDo you want to try another input? (Y/N): ");
            again = sc.next().charAt(0);

        } while (again == 'Y' || again == 'y');

        System.out.println("Program terminated.");

        sc.close();
    }
}
