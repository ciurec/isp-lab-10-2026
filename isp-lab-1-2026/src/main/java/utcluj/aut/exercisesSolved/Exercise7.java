package utcluj.aut.exercisesSolved;

import java.util.Scanner;
import java.util.Random;

/**
 * Creați un joc simplu "Ghicește numărul" în care computerul generează un număr aleatoriu între 1 și 100,
 * iar utilizatorul trebuie să-l ghicească. După fiecare încercare, programul va oferi indicii de tipul "prea mare" sau "prea mic".
 */
public class Exercise7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int target = random.nextInt(100) + 1;
        int guess = -1;
        int attempts = 0;

        while (guess != target) {
            System.out.print("Ghiceste un numar intre 1 si 100: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < target) {
                System.out.println("Prea mic!");
            } else if (guess > target) {
                System.out.println("Prea mare!");
            } else {
                System.out.println("Felicitari! Ai ghicit numarul " + target + " in " + attempts + " incercari.");
            }
        }
    }
}
