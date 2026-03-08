package utcluj.aut.exercisesSolved;

import java.util.Scanner;

/**
 * Implementați un program care convertește un număr din baza 10 în orice bază între 2 și 16.
 */
public class Exercise5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduceti un numar in baza 10: ");
        int number = scanner.nextInt();

        System.out.print("Introduceti baza tinta (2..16): ");
        int base = scanner.nextInt();

        String converted = convertToBase(number, base);
        System.out.println("Numarul " + number + " in baza " + base + " este: " + converted);
    }

    /**
     * Convertește un număr din baza 10 în orice bază între 2 și 16.
     *
     * Algoritm:
     * 1. Cazul special: dacă numărul este 0, returnează "0" direct.
     * 2. Salvează semnul număului (negativ sau pozitiv) și lucrează cu valoarea absolută.
     * 3. Extrage cifre prin împărțiri succesive cu baza:
     *    - Restul împărțirii (value % base) dă cifra în poziția curentă.
     *    - Mapează cifra numerică (0-15) la caracterul corespunzător (0-9, A-F).
     *    - Prepoziționar noua cifră la începutul string-ului.
     *    - Continuă cu value /= base până când value devine 0.
     * 4. Dacă numărul original era negativ, adaugă semnul "-" la început.
     *
     * Exemplu: convertToBase(26, 2)
     * - 26 % 2 = 0 -> result = "0"
     * - 13 % 2 = 1 -> result = "10"
     * -  6 % 2 = 0 -> result = "010"
     * -  3 % 2 = 1 -> result = "1010"
     * -  1 % 2 = 1 -> result = "11010"
     * Rezultat: "11010"
     */
    private static String convertToBase(int number, int base) {
        if (number == 0) {
            return "0";
        }

        char[] digits = "0123456789ABCDEF".toCharArray();
        boolean isNegative = number < 0;
        long value = number;
        if (value < 0) {
            value = -value;
        }

        String result = "";
        while (value > 0) {
            int digit = (int) (value % base);
            result = digits[digit] + result;
            value /= base;
        }

        if (isNegative) {
            return "-" + result;
        }

        return result;
    }
}
