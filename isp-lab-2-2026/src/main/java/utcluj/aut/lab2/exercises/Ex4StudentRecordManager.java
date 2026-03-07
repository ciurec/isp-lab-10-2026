package utcluj.aut.lab2.exercises;

import java.util.Scanner;

/**
 * Application that manages student records using only Strings and arrays.
 * The program allows users to input student records, filter them by grade,
 * and sort them by different criteria.
 * Students should implement all methods to complete the exercise.
 */
public class Ex4StudentRecordManager {

    /**
     * Main method that runs the application.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // TODO: Implement this method
        // 1. Create a scanner to read user input
        // 2. Prompt the user to enter student records (name,age,grade) on separate lines
        // 3. Read and store the records until the user indicates they're done
        // 4. Allow the user to filter records by minimum grade
        // 5. Allow the user to sort the filtered records
        // 6. Display the filtered and sorted records

        // 1. Create a scanner to read user input
        Scanner scanner = new Scanner(System.in);

        // 2. Prompt the user to enter student records
        System.out.println("Enter student records (format: name,age,grade)");
        System.out.println("Type 'done' when finished:");

        // 3. Read and store the records until the user indicates they're done
        String[][] records = new String[100][3]; // Maximum 100 students
        int count = 0;

        while (true) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("done")) {
                break;
            }

            try {
                records[count] = parseStudentRecord(input);
                count++;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid format. Please use: name,age,grade");
            }
        }

        // Create array with actual size
        String[][] actualRecords = new String[count][3];
        for (int i = 0; i < count; i++) {
            actualRecords[i] = records[i];
        }

        // 4. Allow the user to filter records by minimum grade
        String[] options = getFilterAndSortOptions();
        String minGrade = options[0];
        String sortBy = options[1];
        String order = options[2];

        String[][] filteredRecords = filterByGrade(actualRecords, minGrade);

        // 5. Allow the user to sort the filtered records
        boolean ascending = order.equalsIgnoreCase("ascending");
        String[][] sortedRecords = sortRecords(filteredRecords, sortBy, ascending);

        // 6. Display the filtered and sorted records
        displayRecords(sortedRecords);

        scanner.close();
    }

    /**
     * Parses a student record from a string in the format "name,age,grade".
     *
     * @param record the record string to parse
     * @return a string array with [name, age, grade] or null if invalid format
     */
    public static String[] parseStudentRecord(String record) {
        // TODO: Implement this method
        // 1. Split the record by commas
        // 2. Validate that there are exactly 3 parts
        // 3. Return a string array with [name, age, grade]
        // 4. Return null or handle invalid formats  appropriately

        // 1. Split the record by commas
        String[] parts = record.split(",");

        // 2. Validate that there are exactly 3 parts
        if (parts.length != 3) {
            throw new IllegalArgumentException();
        }

        String name = parts[0];
        String ageStr = parts[1];
        String grade = parts[2];

        // 3. Return a string array with [name, age, grade]
        return new String[]{name, ageStr, grade};
    }

    /**
     * Filters student records by a minimum grade threshold.
     *
     * @param records  array of student records, each record is [name, age, grade]
     * @param minGrade the minimum grade threshold as a string
     * @return array of filtered student records
     */
    public static String[][] filterByGrade(String[][] records, String minGrade) {
        int minGradeValue = Integer.parseInt(minGrade);

        int count = 0;
        for (String[] record : records) {
            if (Integer.parseInt(record[2]) >= minGradeValue) {
                count++;
            }
        }

        String[][] filteredRecords = new String[count][3];
        int index = 0;
        for (String[] record : records) {
            if (Integer.parseInt(record[2]) >= minGradeValue) {
                filteredRecords[index++] = record;
            }
        }

        return filteredRecords;
    }

    /**
     * Sorts student records by the given criteria.
     *
     * @param records   array of student records, each record is [name, age, grade]
     * @param sortBy    the sorting criteria ("name", "age", or "grade")
     * @param ascending true for ascending order, false for descending
     * @return a new array with sorted student records
     */
    public static String[][] sortRecords(String[][] records, String sortBy, boolean ascending) {
        // Create a copy of the records
        String[][] sorted = new String[records.length][];
        for (int i = 0; i < records.length; i++) {
            sorted[i] = records[i];
        }

        // Bubble sort
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                boolean shouldSwap = false;

                if (sortBy.equals("name")) {
                    int comparison = sorted[j][0].compareTo(sorted[j + 1][0]);
                    shouldSwap = ascending ? comparison > 0 : comparison < 0;
                } else if (sortBy.equals("age")) {
                    int age1 = Integer.parseInt(sorted[j][1]);
                    int age2 = Integer.parseInt(sorted[j + 1][1]);
                    shouldSwap = ascending ? age1 > age2 : age1 < age2;
                } else if (sortBy.equals("grade")) {
                    int grade1 = Integer.parseInt(sorted[j][2]);
                    int grade2 = Integer.parseInt(sorted[j + 1][2]);
                    shouldSwap = ascending ? grade1 > grade2 : grade1 < grade2;
                }

                if (shouldSwap) {
                    String[] temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        return sorted;
    }

    /**
     * /**
     * Displays student records in a formatted way.
     *
     * @param records array of student records to display
     */
    public static void displayRecords(String[][] records) {
        // TODO: Implement this method
        // 1. Check if there are any records to display
        // 2. Display a header for the output
        // 3. Iterate through each record and format it for display
        // 4. Display each record on a separate line

        // 1. Check if there are any records to display
        if (records == null || records.length == 0) {
            System.out.println("No records to display.");
            return;
        }

        // 2. Display a header for the output
        System.out.println("Student Records:");
        System.out.println("Name\t\tAge\tGrade");
        System.out.println("--------------------------------");

        // 3. Iterate through each record and format it for display
        for (String[] record : records) {
            // 4. Display each record on a separate line
            System.out.println(record[0] + "\t\t" + record[1] + "\t" + record[2]);
        }
    }

    /**
     * Prompts for and reads user input for filtering and sorting options.
     *
     * @return a string array with [minGrade, sortBy, ascending]
     */
    public static String[] getFilterAndSortOptions() {
        // TODO: Implement this method
        // 1. Create a scanner to read user input
        // 2. Prompt the user for minimum grade threshold
        // 3. Prompt the user for sorting criteria (name, age, or grade)
        // 4. Prompt the user for sorting order (ascending or descending)
        // 5. Return the options as a string array

        Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter minimum grade threshold: ");
        String minGrade = scanner.nextLine();

        System.out.print("Sort by (name/age/grade): ");
        String sortBy = scanner.nextLine();

        System.out.print("Sort order (ascending/descending): ");
        String order = scanner.nextLine();

        return new String[]{minGrade, sortBy, order};
    }

    /**
     * Checks if a string can be parsed as an integer.
     *
     * @param str the string to check
     * @return true if the string is a valid integer, false otherwise
     */
    public static boolean isInteger(String str) {
        // TODO: Implement this method
        // 1. Try to parse the string as an integer
        // 2. Return true if successful, false if it causes an exception

        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}