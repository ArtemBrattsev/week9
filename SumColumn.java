/**
 * SumColumn.java
 * COP2250 - Assignment 8 (Exercise 8.1)
 *
 * Write a method that returns the sum of all elements in a
 * specified column in a matrix. Write a test program that
 * reads a 3-by-4 matrix and displays the sum of each column.
 *
 * DIRECTIONS: Follow each STEP below. Do them in order.
 *             Compile and test after each STEP.
 */
import java.util.Scanner;

public class SumColumn {

    // ========================================
    // STEP 1: sumColumn method
    // Returns the sum of a specific column
    // ========================================
    public static double sumColumn(double[][] m, int columnIndex) {
        double sum = 0;

        // Loop through each row and add values in the given column
        for (int i = 0; i < m.length; i++) {
            sum += m[i][columnIndex];
        }

        return sum;
    }

    public static void main(String[] args) {

        // STEP 2: Create Scanner
        Scanner input = new Scanner(System.in);

        // STEP 3: Declare 3x4 matrix
        double[][] m = new double[3][4];

        // STEP 4: Read matrix values
        System.out.println("Enter a 3-by-4 matrix row by row:");
        for (int i = 0; i < m.length; i++) {          // rows
            for (int j = 0; j < m[0].length; j++) {   // columns
                m[i][j] = input.nextDouble();
            }
        }

        // STEP 5: Display column sums
        for (int col = 0; col < m[0].length; col++) {
            System.out.println("Sum of column " + col + " is " + sumColumn(m, col));
        }

        // STEP 6: Close scanner
        input.close();
    }
}