package utcluj.aut.exercisesSolved;

import java.util.Scanner;

/**
 * Scrieți un program care verifică dacă un an este bisect.
 * Un an este bisect dacă este divizibil cu 4 dar nu cu 100, sau dacă este divizibil cu 400.
 */
public class Exercise1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a year: ");
        int year = scanner.nextInt();
        System.out.println("Is the year " + year + " a leap year? " + isLeapYear(year));
    }

    private static boolean isLeapYear(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            return true;
        }
        return false;
    }
}
