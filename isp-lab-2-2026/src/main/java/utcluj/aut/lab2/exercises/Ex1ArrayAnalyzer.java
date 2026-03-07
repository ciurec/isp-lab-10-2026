package utcluj.aut.lab2.exercises;

import java.util.Random;

/**
 * Class for generating and analyzing arrays of random integers.
 * Students should implement all methods to pass the unit tests.
 */
public class Ex1ArrayAnalyzer {

    /**
     * Generates an array of random size between 25 and 150,
     * filled with random integers between -100 and 100.
     *
     * @return an array of random integers
     */
    public int[] generateArray() {

        Random random = new Random();
        int randomNumber = random.nextInt(126) + 25; // Between 25 and 150
        int[] array = new int[randomNumber];
        for (int i = 0; i < randomNumber; i++) {
            array[i] = random.nextInt(201) - 100;
        }
        return array;
        // TODO: Implement this method
        // 1. Generate a random size between 25 and 150
        // 2. Create an array of that size
        // 3. Fill the array with random integers between -100 and 100
        // 4. Return the array
    }

    /**
     * Calculates the average value of all elements in the given array.
     *
     * @param array the array to analyze
     * @return the average value of all elements
     */
    public double calculateAverage(int[] array) {
        if (array.length == 0) {
            return 0.0; // Handle edge case of empty array
        }
        double sum = 0;
        for (int value : array) {
            sum += value;
        }
        return sum / array.length;
        // TODO: Implement this method
        // 1. Calculate the sum of all elements in the array
        // 2. Return the average (sum divided by length)
        // 3. Handle edge case of empty array
    }

    /**
     * Counts how many elements are above and below the given average.
     *
     * @param array   the array to analyze
     * @param average the average value to compare against
     * @return an array of 2 integers: [countAbove, countBelow]
     */
    public int[] countAboveBelowAverage(int[] array, double average) {
        int aboveAverage = 0;
        int belowAverage = 0;
        for (int value : array) {
            if (value > average) {
                aboveAverage++;
            } else if (value < average) {
                belowAverage++;
            }
        }
        return new int[] {aboveAverage, belowAverage};
    }

    public static void main(String[] args) {

        Ex1ArrayAnalyzer ex1ArrayAnalyzer = new Ex1ArrayAnalyzer();
        int [] array = ex1ArrayAnalyzer.generateArray();
        double average = ex1ArrayAnalyzer.calculateAverage(array);
        System.out.println("Average: " + average);
        int [] counts = ex1ArrayAnalyzer.countAboveBelowAverage(array, average);
        System.out.println("Count above average: " + counts[0]);
        System.out.println("Count above average: " + counts[1]);
        // TODO: Implement the main method
        // 1. Create an instance of ArrayAnalyzer
        // 2. Generate a random array
        // 3. Calculate the average of the array
        // 4. Count elements above and below the average
        // 5. Print the results
    }
}
