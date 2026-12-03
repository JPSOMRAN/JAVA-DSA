import java.util.Scanner;

public class q682DArrayInput {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // 1. Ask for matrix dimensions
            System.out.print("Enter number of rows: ");
            int rows = sc.nextInt();

            System.out.print("Enter number of columns: ");
            int cols = sc.nextInt();

            int[][] matrix = new int[rows][cols];

            // 2. Take user input for each cell
            System.out.println("Enter " + (rows * cols) + " numbers:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print("Element [" + i + "][" + j + "]: ");
                    matrix[i][j] = sc.nextInt();
                }
            }

            // 3. Print the completed 2D array
            System.out.println("\nYour Matrix:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print(matrix[i][j] + "\t"); // \t aligns columns neatly
                }
                System.out.println(); // Moves to the next line after each row
            }
        }
    }
}
/*
 */
