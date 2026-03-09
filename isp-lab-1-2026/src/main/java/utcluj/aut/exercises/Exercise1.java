package utcluj.aut.exercises;

/**
 * Scrieți un program care verifică dacă un an este bisect.
 * Un an este bisect dacă este divizibil cu 4 dar nu cu 100, sau dacă este divizibil cu 400.
 */
public class Exercise1 {
    public static void main(String[] args) {

        int year = 2020;
        System.out.println("Is " + year + " a leap year? " + isLeapYear(year));
        System.out.println("Is " + year + " a leap year? " + isLeapYear(year));
    }

    static boolean isLeapYear(int year) {

        if (year % 4 == 0 && year % 100 != 0) {
            return true;
        } else if (year % 400 == 0) {
            return true;
        } else {
            return false;
        }
    }
}
