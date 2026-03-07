package utcluj.aut.lab2.exercises;

/**
 * Class implementing the Bulls and Cows number guessing game.
 * Students should implement all methods to pass the unit tests.
 */
public class Ex6BullsAndCowsGame {
    private String secretNumber;

    /**
     * Creates a new game with a random secret number.
     */
    public Ex6BullsAndCowsGame() {
        this.secretNumber = generateSecretNumber();
    }

    /**
     * Creates a new game with the specified secret number (for testing).
     *
     * @param secretNumber the secret number to use
     */
    public Ex6BullsAndCowsGame(String secretNumber) {
        this.secretNumber = secretNumber;
    }

    /**
     * Generates a random 4-digit number with no repeated digits.
     *
     * @return a string representing the 4-digit number
     */
    public static String generateSecretNumber() {
        // TODO: Implement this method
        // 1. Generate 4 unique random digits (no repeats)
        // 2. Concatenate them into a string
        // 3. Return the string

        java.util.Random random = new java.util.Random();
        String result = "";

        while (result.length() < 4) {
            int digit = random.nextInt(10);
            String digitStr = String.valueOf(digit);
            if (result.indexOf(digitStr) == -1) {
                result += digitStr;
            }
        }

        return result;
    }

    /**
     * Evaluates a guess against the secret number.
     *
     * @param guess the guess to evaluate
     * @return an array with [bulls, cows]
     * @throws IllegalArgumentException if the guess is invalid
     */
    public int[] evaluateGuess(String guess) {
        // TODO: Implement this method
        // 1. Validate the guess (4 digits, no repeats)
        // 2. Count bulls (correct digit in correct position)
        // 3. Count cows (correct digit in wrong position)
        // 4. Return both counts as an array [bulls, cows]

        if (guess == null || guess.length() != 4) {
            throw new IllegalArgumentException("Guess must be 4 digits");
        }

        for (int i = 0; i < 4; i++) {
            if (!Character.isDigit(guess.charAt(i))) {
                throw new IllegalArgumentException("Guess must contain only digits");
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                if (guess.charAt(i) == guess.charAt(j)) {
                    throw new IllegalArgumentException("Guess must not have repeated digits");
                }
            }
        }

        int bulls = 0;
        int cows = 0;

        for (int i = 0; i < 4; i++) {
            if (guess.charAt(i) == secretNumber.charAt(i)) {
                bulls++;
            } else if (secretNumber.indexOf(guess.charAt(i)) != -1) {
                cows++;
            }
        }

        return new int[]{bulls, cows};
    }

    /**
     * Plays the game with a predetermined list of guesses (for testing).
     *
     * @param guesses the list of guesses to try
     * @return the number of attempts needed to guess correctly
     */
    public int playTestGame(String[] guesses) {
        // TODO: Implement this method
        // 1. Iterate through each guess
        // 2. Evaluate the guess
        // 3. If all bulls, return the number of attempts
        // 4. If no correct guess, return the number of guesses

        for (int i = 0; i < guesses.length; i++) {
            int[] result = evaluateGuess(guesses[i]);
            int bulls = result[0];

            if (bulls == 4) {
                return i + 1;
            }
        }

        return guesses.length;
    }

    /**
     * Plays an interactive game with user input.
     */
    public void play() {
        // TODO: Implement this method
        // 1. Create a scanner for user input
        // 2. Loop until the user guesses correctly
        // 3. Validate and evaluate each guess
        // 4. Display the number of bulls and cows
        // 5. Track the number of attempts
        // 6. Display the final result

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int attempts = 0;
        boolean won = false;

        System.out.println("Welcome to Bulls and Cows!");
        System.out.println("Guess the 4-digit number (no repeated digits).");

        while (!won) {
            System.out.print("Enter your guess: ");
            String guess = scanner.nextLine();
            attempts++;

            try {
                int[] result = evaluateGuess(guess);
                int bulls = result[0];
                int cows = result[1];

                System.out.println("Bulls: " + bulls + ", Cows: " + cows);

                if (bulls == 4) {
                    won = true;
                    System.out.println("Congratulations! You won in " + attempts + " attempts!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid guess: " + e.getMessage());
                attempts--;
            }
        }

        scanner.close();
    }
}
