package utcluj.aut.exercises;

/**
 * Scrieți un program care verifică dacă un an este bisect.
 * Un an este bisect dacă este divizibil cu 4 dar nu cu 100, sau dacă este divizibil cu 400.
 */
public class Exercise1 {
    public static void main(String[] args) {
         System.out.println("Hello, World!");
         int year = 2021;
         boolean isLeap = isLeapYear(year);
        System.out.println(year + " is a leap year: " + isLeap);
    }


    private static boolean isLeapYear(int year) {
        // 1. Check if the year is divisible by 4 and not divisible by 100
        // 2. Or check if the year is divisible by 400
        // 3. Return true if it's a leap year, false otherwise
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return true;
        } else {
            return false;
        }
    }
}
