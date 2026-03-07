package utcluj.aut.lab2.exercises;

/**
 * Class for analyzing strings.
 * Students should implement all methods to pass the unit tests.
 */
public class Ex5StringAnalyzer {

    /**
     * Parses the input string into an array of strings, splitting by semicolons.
     *
     * @param input the input string to parse
     * @return an array of strings
     */
    public String[] parseInput(String input) {
        // TODO: Implement this method
        // 1. Split the input by semicolons
        // 2. Return the resulting array of strings

        return input.split(";");
    }

    /**
     * Finds the longest string(s) in the array.
     * If multiple strings have the same length, all are returned.
     *
     * @param strings the array of strings to analyze
     * @return an array of the longest strings
     */
    public String[] findLongest(String[] strings) {
        // TODO: Implement this method
        // 1. Find the maximum string length in the array
        // 2. Collect all strings with that length
        // 3. Return the array of longest strings

        int maxLength = 0;
        for (String str : strings) {
            if (str.length() > maxLength) {
                maxLength = str.length();
            }
        }

        int count = 0;
        for (String str : strings) {
            if (str.length() == maxLength) {
                count++;
            }
        }

        String[] longest = new String[count];
        int index = 0;
        for (String str : strings) {
            if (str.length() == maxLength) {
                longest[index++] = str;
            }
        }

        return longest;
    }

    /**
     * Finds the shortest string(s) in the array.
     * If multiple strings have the same length, all are returned.
     *
     * @param strings the array of strings to analyze
     * @return an array of the shortest strings
     */
    public String[] findShortest(String[] strings) {
        // TODO: Implement this method
        // 1. Find the minimum string length in the array
        // 2. Collect all strings with that length
        // 3. Return the array of shortest strings

        int minLength = Integer.MAX_VALUE;
        for (String str : strings) {
            if (str.length() < minLength) {
                minLength = str.length();
            }
        }

        int count = 0;
        for (String str : strings) {
            if (str.length() == minLength) {
                count++;
            }
        }

        String[] shortest = new String[count];
        int index = 0;
        for (String str : strings) {
            if (str.length() == minLength) {
                shortest[index++] = str;
            }
        }

        return shortest;
    }

    /**
     * Counts the number of vowels in each string.
     *
     * @param strings the array of strings to analyze
     * @return an array of vowel counts
     */
    public int[] countVowels(String[] strings) {
        // TODO: Implement this method
        // 1. Create a array to store the counts
        // 2. For each string, count the vowels (a, e, i, o, u)
        // 3. Store the counts in an array, in the same order as the strings
        // 4. Return the array

        int[] vowelCounts = new int[strings.length];

        for (int i = 0; i < strings.length; i++) {
            int count = 0;
            for (char c : strings[i].toCharArray()) {
                if ("aeiouyAEIOUY".indexOf(c) != -1) {
                    count++;
                }
            }
            vowelCounts[i] = count;
        }

        return vowelCounts;
    }

    /**
     * Counts the number of consonants in each string.
     *
     * @param strings the array of strings to analyze
     * @return an array of integers representing the consonant count for each string
     */
    public int[] countConsonants(String[] strings) {
        // TODO: Implement this method
        // 1. Create an array to store the counts
        // 2. For each string, count the consonants (non-vowels that are letters)
        // 3. Return the array

        int[] consonantCounts = new int[strings.length];

        for (int i = 0; i < strings.length; i++) {
            int count = 0;
            for (char c : strings[i].toCharArray()) {
                if (Character.isLetter(c) && "aeiouAEIOU".indexOf(c) == -1) {
                    count++;
                }
            }
            consonantCounts[i] = count;
        }

        return consonantCounts;
    }

    /**
     * Finds the string(s) with the most vowels.
     * If multiple strings have the same number of vowels, all are returned.
     *
     * @param strings the array of strings to analyze
     * @return an array of strings with the most vowels
     */
    public String[] findMostVowels(String[] strings) {
        // TODO: Implement this method
        // 1. Count vowels in each string
        // 2. Find the maximum vowel count
        // 3. Collect all strings with that count
        // 4. Return the array

        int[] vowelCounts = countVowels(strings);

        int maxVowels = 0;
        for (int count : vowelCounts) {
            if (count > maxVowels) {
                maxVowels = count;
            }
        }

        int resultCount = 0;
        for (int count : vowelCounts) {
            if (count == maxVowels) {
                resultCount++;
            }
        }

        String[] result = new String[resultCount];
        int index = 0;
        for (int i = 0; i < strings.length; i++) {
            if (vowelCounts[i] == maxVowels) {
                result[index++] = strings[i];
            }
        }

        return result;
    }

    /**
     * Finds the string(s) with the most consonants.
     * If multiple strings have the same number of consonants, all are returned.
     *
     * @param strings the array of strings to analyze
     * @return an array of strings with the most consonants
     */
    public String[] findMostConsonants(String[] strings) {
        // TODO: Implement this method
        // 1. Count consonants in each string
        // 2. Find the maximum consonant count
        // 3. Collect all strings with that count
        // 4. Return the array

        int[] consonantCounts = countConsonants(strings);

        int maxConsonants = 0;
        for (int count : consonantCounts) {
            if (count > maxConsonants) {
                maxConsonants = count;
            }
        }

        int resultCount = 0;
        for (int count : consonantCounts) {
            if (count == maxConsonants) {
                resultCount++;
            }
        }

        String[] result = new String[resultCount];
        int index = 0;
        for (int i = 0; i < strings.length; i++) {
            if (consonantCounts[i] == maxConsonants) {
                result[index++] = strings[i];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        // TODO: Implement the main method
        // 1. Create an instance of StringAnalyzer
        // 2. Parse the input string into an array of strings
        // 3. Find and print the longest and shortest strings
        // 4. Count and print the number of vowels and consonants in each string
        // 5. Find and print the strings with the most vowels and consonants

        Ex5StringAnalyzer analyzer = new Ex5StringAnalyzer();

        String input = "hello;world;java;programming;code";
        String[] strings = analyzer.parseInput(input);

        System.out.println("Original strings:");
        for (String str : strings) {
            System.out.println("  " + str);
        }
        System.out.println();

        String[] longest = analyzer.findLongest(strings);
        System.out.println("Longest string(s):");
        for (String str : longest) {
            System.out.println("  " + str);
        }
        System.out.println();

        String[] shortest = analyzer.findShortest(strings);
        System.out.println("Shortest string(s):");
        for (String str : shortest) {
            System.out.println("  " + str);
        }
        System.out.println();

        int[] vowelCounts = analyzer.countVowels(strings);
        int[] consonantCounts = analyzer.countConsonants(strings);

        System.out.println("Vowel and consonant counts:");
        for (int i = 0; i < strings.length; i++) {
            System.out.println("  " + strings[i] + ": " + vowelCounts[i] +
                             " vowels, " + consonantCounts[i] + " consonants");
        }
        System.out.println();

        String[] mostVowels = analyzer.findMostVowels(strings);
        System.out.println("String(s) with most vowels:");
        for (String str : mostVowels) {
            System.out.println("  " + str);
        }
        System.out.println();

        String[] mostConsonants = analyzer.findMostConsonants(strings);
        System.out.println("String(s) with most consonants:");
        for (String str : mostConsonants) {
            System.out.println("  " + str);
        }
    }
}