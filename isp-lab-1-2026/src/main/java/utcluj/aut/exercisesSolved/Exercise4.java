package utcluj.aut.exercisesSolved;

import java.util.Scanner;

/**
 * Creați un program care afișează un triunghi Pascal cu n rânduri.
 */
public class Exercise4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduceti numarul de randuri: ");
        int rows = scanner.nextInt();

        printPascalsTriangle(rows);
    }

    private static void printPascalsTriangle(int rows) {
        if (rows <= 0) {
            System.out.println("Numarul de randuri trebuie sa fie pozitiv.");
            return;
        }

        int[][] triangle = buildPascalsTriangleMatrix(rows);

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col <= row; col++) {
                System.out.print(triangle[row][col] + " ");
            }
            System.out.println();
        }
    }

    private static int[][] buildPascalsTriangleMatrix(int rows) {
        int[][] triangle = new int[rows][rows];

        for (int row = 0; row < rows; row++) {
            triangle[row][0] = 1;
            triangle[row][row] = 1;

            for (int col = 1; col < row; col++) {
                triangle[row][col] = triangle[row - 1][col - 1] + triangle[row - 1][col];
            }
        }

        return triangle;
    }
}
