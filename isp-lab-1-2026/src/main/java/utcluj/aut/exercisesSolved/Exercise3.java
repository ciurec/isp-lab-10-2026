package utcluj.aut.exercisesSolved;

import java.util.Scanner;

/**
 * Scrieți un program care calculează suma cifrelor unui număr întreg pozitiv.
 */
public class Exercise3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduceti un numar intreg pozitiv: ");
        int number = scanner.nextInt();
        if (number < 0) {
            return;
        }
        int sum = sumOfDigits(number);
        System.out.println("Suma cifrelor pentru " + number + " este: " + sum);
    }



    private static int sumOfDigits(int number) {
        int sum = 0;
        int value = number;
        while (value > 0) {
            sum += value % 10;
            value /= 10;
        }
        return sum;
    }
}
