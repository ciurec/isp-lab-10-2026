package utcluj.aut.exercisesSolved;

/**
 * Implementați un program care afișează toate numerele prime din intervalul [1, 100].
 */
public class Exercise2 {
    public static void main(String[] args) {
        for (int n = 1; n <= 100; n++) {
            if (isPrime(n)) {
                System.out.println(n);
            }
        }
    }

    private static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) {
                return false;
            }
        }

        return true;
    }
}
