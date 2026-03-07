package utcluj.aut.lab2.exercises;

import java.util.Scanner;

/**
 * Class for calculating factorials using recursive and non-recursive approaches.
 * Students should implement all methods to pass the unit tests.
 */
public class Ex3FactorialCalculator {

    /**
     * Calculates the factorial of n using recursion.
     *
     * @param n the number to calculate factorial for
     * @return the factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public long recursiveFactorial(int n) {
        // TODO: Implement this method using recursion
        // 1. Validate that n is not negative, throw IllegalArgumentException if it is
        // 2. Implement the recursive algorithm for factorial
        // 3. Remember the base case (0! = 1)
        if (n<0){
            throw new IllegalArgumentException("Negative");
        }
        if(n >= 1){
            return n * recursiveFactorial(n-1);
        } else {
            return 1;
            }
    }

    /**
     * Calculates the factorial of n using a non-recursive approach.
     *
     * @param n the number to calculate factorial for
     * @return the factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public long nonRecursiveFactorial(int n) {
        // TODO: Implement this method using a loop (not recursion)
        // 1. Validate that n is not negative, throw IllegalArgumentException if it is
        // 2. Implement a loop-based algorithm for factorial
        // 3. Remember the base case (0! = 1)
        if (n < 0) {
            throw new IllegalArgumentException("The number must be positive");
        } else if (n == 0) {
            return 1;
        } else {
            long result = 1;
            for (int i = 1; i <= n; i++) {
                result *= i;
            }
            return result;
        }
    }

    /**
     * Compares the execution time of both factorial methods.
     *
     * @param n the number to calculate factorial for
     * @return an array with [recursiveTime, nonRecursiveTime] in nanoseconds
     */
    public long[] compareExecutionTime(int n) {
        // TODO: Implement this method
        // 1. Measure the execution time of recursiveFactorial
        // 2. Measure the execution time of nonRecursiveFactorial
        // 3. Return both times in an array

        long startTime, endTime;
        startTime = System.nanoTime();
        recursiveFactorial(n);
        endTime = System.nanoTime();
        long recursiveTime = endTime - startTime;

        startTime = System.nanoTime();
        nonRecursiveFactorial(n);
        endTime = System.nanoTime();
        long nonRecursiveTime = endTime - startTime;

        return new long[]{recursiveTime, nonRecursiveTime};
    }

     public static void main(String[] args) {
        // TODO: Implement the main method
        // 1. Create an instance of FactorialCalculator
        // 2. Read an integer input from the user
        // 3. Calculate the factorial using both recursive and non-recursive methods
        // 4. Compare the execution times of both methods
        // 5. Print the results (factorials and execution times)
         // ✅ Corrected class instance
         Ex3FactorialCalculator calculator = new Ex3FactorialCalculator();

         Scanner scanner = new Scanner(System.in);
         System.out.print("Enter a number: ");
         int n = scanner.nextInt();
         scanner.close();

         long recursiveFactorial = calculator.recursiveFactorial(n);
         long nonRecursiveFactorial = calculator.nonRecursiveFactorial(n);

         long[] executionTimes = calculator.compareExecutionTime(n);

         System.out.println("Factorial of " + n + " (recursive): " + recursiveFactorial);
         System.out.println("Factorial of " + n + " (non-recursive): " + nonRecursiveFactorial);
         System.out.println("Execution time for recursive factorial: " + executionTimes[0] + " nanoseconds");
         System.out.println("Execution time for non-recursive factorial: " + executionTimes[1] + " nanoseconds");
    }
}
