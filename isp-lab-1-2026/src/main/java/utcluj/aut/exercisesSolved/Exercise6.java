package utcluj.aut.exercisesSolved;

import java.util.Scanner;

/**
 * Scrieți un program care să determine dacă un șir de caractere este palindrom
 * (se citește la fel de la stânga la dreapta și de la dreapta la stânga).
 */
public class Exercise6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduceti un sir de caractere: ");
        String input = scanner.nextLine();

        boolean isPalindrome = isPalindrome(input);
        System.out.println("\"" + input + "\" este palindrom? " + isPalindrome);
    }

    private static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
