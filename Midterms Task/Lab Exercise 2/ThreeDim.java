/* Student Name: Evian Aya G. Semaña
    Course: BSIT
    Activity: 3 Dimensional Array
    Exercise: Exercise 2
    Description: It collects user input for a 3D array, calculates the total of 
    all elements, and allows the user to repeat the process if desired.
*/
import java.util.Scanner;

public class ThreeDim {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char again;

        // Do-While loop: runs at least once and repeats while the user answers Y
        do {
            // Declare and create a 3D array: 2 layers, 2 rows, 2 columns
            int[][][] threeDim = new int[2][2][2];
            
            // Holds the sum of all elements (starts at 0 for every new try)
            int total = 0;

            System.out.println("Enter the values for 3D Array:");

            // 1st loop = layers (l)
            for (int l = 0; l < threeDim.length; l++) {
                System.out.println("Layer[" + (l + 1) + "]: ");

                // 2nd loop = rows, 3rd loop = columns
                for (int r = 0; r < threeDim[l].length; r++) {
                    for (int c = 0; c < threeDim[l][r].length; c++) {

                        // Ask for one element using its index 
                        System.out.print("Element[" + l + "][" + r + "][" + c + "]: ");
                        threeDim[l][r][c] = sc.nextInt();

                        // Add the element to the total right after it is entered
                        total += threeDim[l][r][c];
                    }
                }
            }

            // 2 layers x 2 rows x 2 columns = 8 elements
            System.out.println("\nThe array has 8 number of elements.");

            total += 0;

            System.out.println("The total is... " + total);

            System.out.print("Do you want to try again? [Y/N]: ");
            again = sc.next().charAt(0);

        } while (again == 'Y' || again == 'y');

        sc.close();
    }
}
