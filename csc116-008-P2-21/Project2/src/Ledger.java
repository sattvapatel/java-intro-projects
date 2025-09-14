import java.util.Scanner;

/**
 * A program to manage a ledger of financial entries, including credits and debits.
 * Users can add entries, view the full ledger, or filter entries by credits or debits.
 * @Author: Sattva Patel
 * @Version: 03/01/2025
 */
public class Ledger {

    /**
     * Checks if a given year is a leap year.
     *
     * @param year The year to check.
     * @return True if the year is a leap year, false otherwise.
     */
    public static boolean isLeapYear(int year) {
        if (year > 0 && year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Adds a new entry to the ledger.
     *
     * @param numberOfEntries The current number of entries in the ledger.
     * @param dates The array storing dates of entries.
     * @param descriptions The array storing descriptions of entries.
     * @param amounts The array storing amounts of entries.
     * @param date The date of the new entry.
     * @param description The description of the new entry.
     * @param amount The amount of the new entry.
     * @return The updated number of entries after adding the new entry.
     *
     * @throws IllegalArgumentException If the number of entries is negative.
     * @throws IllegalArgumentException If the dates array is null.
     * @throws IllegalArgumentException If the descriptions array is null.
     * @throws IllegalArgumentException If the amounts array is null.
     * @throws IllegalArgumentException If there's no room for a new date.
     * @throws IllegalArgumentException If there's no room for a new description.
     * @throws IllegalArgumentException If there's no room for a new amount.
     * @throws IllegalArgumentException If any existing date is null.
     * @throws IllegalArgumentException If any existing description is null.
     * @throws IllegalArgumentException If any existing amount is zero.
     * @throws IllegalArgumentException If the new date is null.
     * @throws IllegalArgumentException If the new description is null.
     * @throws IllegalArgumentException If the new amount is zero.
     */
    public static int addEntry(int numberOfEntries, String[] dates, String[] descriptions,
                              int[] amounts, String date, String description, int amount) {
        if (numberOfEntries < 0) {
            throw new IllegalArgumentException("Negative number of entries");
        }
        if (dates == null) {
            throw new IllegalArgumentException("Null dates");
        }
        if (descriptions == null) {
            throw new IllegalArgumentException("Null description");
        }
        if (amounts == null) {
            throw new IllegalArgumentException("Null amounts");
        }
        if (numberOfEntries >= dates.length) {
            throw new IllegalArgumentException("No room for date");
        }
        if (numberOfEntries >= descriptions.length) {
            throw new IllegalArgumentException("No room for description");
        }
        if (numberOfEntries >= amounts.length) {
            throw new IllegalArgumentException("No room for amount");
        }

        // Check existing entries for null or invalid values
        for (int i = 0; i < numberOfEntries; i++) {
            if (dates[i] == null) {
                throw new IllegalArgumentException("Null date");
            }
            if (descriptions[i] == null) {
                throw new IllegalArgumentException("Null description");
            }
            if (amounts[i] == 0) {
                throw new IllegalArgumentException("Zero amount");
            }
        }

        // Validate the new entry
        if (date == null) {
            throw new IllegalArgumentException("Cannot add null date");
        }
        if (description == null) {
            throw new IllegalArgumentException("Cannot add null description");
        }
        if (amount == 0) {
            throw new IllegalArgumentException("Cannot add zero amount");
        }

        // Add the new entry to the arrays
        dates[numberOfEntries] = date;
        descriptions[numberOfEntries] = description;
        amounts[numberOfEntries] = amount;

        // Return the updated number of entries
        return numberOfEntries + 1;
    }

    /**
     * Checks common conditions for the ledger, credits, and debits methods.
     *
     * @param numberOfEntries The current number of entries in the ledger.
     * @param dates The array storing dates of entries.
     * @param descriptions The array storing descriptions of entries.
     * @param amounts The array storing amounts of entries.
     *
     * @throws IllegalArgumentException If the number of entries is negative.
     * @throws IllegalArgumentException If the dates array is null.
     * @throws IllegalArgumentException If the descriptions array is null.
     * @throws IllegalArgumentException If the amounts array is null.
     * @throws IllegalArgumentException If there are too few dates.
     * @throws IllegalArgumentException If there are too few descriptions.
     * @throws IllegalArgumentException If there are too few amounts.
     * @throws IllegalArgumentException If any existing date is null.
     * @throws IllegalArgumentException If any existing description is null.
     * @throws IllegalArgumentException If any existing amount is zero.
     */
    public static void checkCommonConditions(int numberOfEntries, String[] dates, String[] descriptions, int[] amounts) {
        if (numberOfEntries < 0) {
            throw new IllegalArgumentException("Negative number of entries");
        }
        if (dates == null) {
            throw new IllegalArgumentException("Null dates");
        }
        if (descriptions == null) {
            throw new IllegalArgumentException("Null descriptions");
        }
        if (amounts == null) {
            throw new IllegalArgumentException("Null amounts");
        }
        if (dates.length < numberOfEntries) {
            throw new IllegalArgumentException("Too few dates");
        }
        if (descriptions.length < numberOfEntries) {
            throw new IllegalArgumentException("Too few descriptions");
        }
        if (amounts.length < numberOfEntries) {
            throw new IllegalArgumentException("Too few amounts");
        }

        // Check existing entries for null or invalid values
        for (int i = 0; i < numberOfEntries; i++) {
            if (dates[i] == null) {
                throw new IllegalArgumentException("Null date");
            }
            if (descriptions[i] == null) {
                throw new IllegalArgumentException("Null description");
            }
            if (amounts[i] == 0) {
                throw new IllegalArgumentException("Zero amount");
            }
        }
    }

    /**
     * Generates a formatted string of all ledger entries.
     *
     * @param numberOfEntries The current number of entries in the ledger.
     * @param dates The array storing dates of entries.
     * @param descriptions The array storing descriptions of entries.
     * @param amounts The array storing amounts of entries.
     * @return A formatted string of all ledger entries, or an empty string if there are no entries.
     *
     * @throws IllegalArgumentException If any input is invalid (e.g., null arrays, invalid amounts, etc.).
     */
    public static String getLedger(int numberOfEntries, String[] dates, String[] descriptions, int[] amounts) {
        checkCommonConditions(numberOfEntries, dates, descriptions, amounts);
        if (numberOfEntries == 0) {
            return ""; // No entries to display
        }

        int runningBalance = 0;
        String ledger = "";

        // Loop through each entry and format it
        for (int i = 0; i < numberOfEntries; i++) {
            runningBalance += amounts[i];
            String row = toString(dates[i], descriptions[i], amounts[i], runningBalance);
            ledger += row + "\n";
        }

        return ledger;
    }

    /**
     * Generates a formatted string of all credit entries (positive amounts).
     *
     * @param numberOfEntries The current number of entries in the ledger.
     * @param dates The array storing dates of entries.
     * @param descriptions The array storing descriptions of entries.
     * @param amounts The array storing amounts of entries.
     * @return A formatted string of all credit entries, or an empty string if there are no credits.
     *
     * @throws IllegalArgumentException If any input is invalid (e.g., null arrays, invalid amounts, etc.).
     */
    public static String getCredits(int numberOfEntries, String[] dates, String[] descriptions, int[] amounts) {
        checkCommonConditions(numberOfEntries, dates, descriptions, amounts);
        if (numberOfEntries == 0) {
            return ""; // No entries to display
        }

        String credits = "";
        int runningBalance = 0;

        // Loop through each entry and filter for credits (positive amounts)
        for (int i = 0; i < numberOfEntries; i++) {
            if (amounts[i] > 0) {
                runningBalance += amounts[i];
                String row = toString(dates[i], descriptions[i], amounts[i], runningBalance);
                credits += row + "\n";
            }
        }

        return credits;
    }

    /**
     * Generates a formatted string of all debit entries (negative amounts).
     *
     * @param numberOfEntries The current number of entries in the ledger.
     * @param dates The array storing dates of entries.
     * @param descriptions The array storing descriptions of entries.
     * @param amounts The array storing amounts of entries.
     * @return A formatted string of all debit entries, or an empty string if there are no debits.
     *
     * @throws IllegalArgumentException If any input is invalid (e.g., null arrays, invalid amounts, etc.).
     */
    public static String getDebits(int numberOfEntries, String[] dates, String[] descriptions, int[] amounts) {
        checkCommonConditions(numberOfEntries, dates, descriptions, amounts);
        if (numberOfEntries == 0) {
            return ""; // No entries to display
        }

        String debits = "";
        int runningBalance = 0;

        // Loop through each entry and filter for debits (negative amounts)
        for (int i = 0; i < numberOfEntries; i++) {
            if (amounts[i] < 0) {
                runningBalance += amounts[i];
                String row = toString(dates[i], descriptions[i], amounts[i], runningBalance);
                debits += row + "\n";
            }
        }

        return debits;
    }

    /**
     * Formats a single ledger entry into a string.
     *
     * @param date The date of the entry.
     * @param description The description of the entry.
     * @param amount The amount of the entry.
     * @param balance The running balance after this entry.
     * @return A formatted string representing the entry.
     */
    public static String toString(String date, String description, int amount, int balance) {
        return String.format("%8s %-20s %6d %6d", date, description, amount, balance);
    }

    /**
     * The main method used for input and running the program.
     *
     */
    public static void main(String[] args) {
        // Initialize Scanner for user input
        Scanner input = new Scanner(System.in);
        final int[] DAYS_PER_MONTH = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        String option = "";  // Option for the menu (E, L, C, D, or Q)

        // Arrays for ledger storage
        String[] dates = new String[30];  // Set size to 30 as per requirements
        String[] descriptions = new String[30];
        int[] amounts = new int[30];
        int numberOfEntries = 0;  // Counter for number of entries

        // Display the menu and process user input
        while (!option.equalsIgnoreCase("Q")) {
            displayMenu();
            option = input.nextLine();

            if (option.equalsIgnoreCase("E")) {
                // Check if ledger is full
                if (numberOfEntries >= dates.length) {
                    System.out.println("Ledger is full. Cannot add more entries.");
                    continue;
                }

                // Validate the year, month, and day before accepting entry
                int year = 0;
                int month = 0;
                int day = 0;

                // Year validation
                while (true) {
                    System.out.print("Enter the year (2020-2050): ");
                    year = input.nextInt();
                    if (year < 2020 || year > 2050) {
                        System.out.println("Invalid year. Please enter a year between 2020 and 2050.");
                    } else {
                        break;
                    }
                }

                // Month validation
                while (true) {
                    System.out.print("Enter the month (1-12): ");
                    month = input.nextInt();
                    if (month < 1 || month > 12) {
                        System.out.println("Invalid month. Please enter a month between 1 and 12.");
                    } else {
                        break;
                    }
                }

                // Day validation based on the month and whether it's a leap year
                while (true) {
                    // Handles the user prompt for if it is February so (1-29) shows up instead of (1-28)
                    if (month == 2 && isLeapYear(year)) {
                        System.out.print("Enter the day (1-29): ");
                        day = input.nextInt();
                    } else {
                        System.out.print("Enter the day (1-" + DAYS_PER_MONTH[month] + "): ");
                        day = input.nextInt();
                    }

                    // Adjust for leap year if February
                    if (month == 2 && isLeapYear(year)) {
                        if (day < 1 || day > 29) {
                            System.out.println("Invalid day for the given month/year. Please try again.");
                        } else {
                            break;
                        }
                    } else {
                        if (day < 1 || day > DAYS_PER_MONTH[month]) {
                            System.out.println("Invalid day for the given month. Please try again.");
                        } else {
                            break;
                        }
                    }
                }

                // Construct the date as MM/DD/YYYY format
                String date = String.format("%02d/%02d/%d", month, day, year);

                // Gather the description
                input.nextLine();  // Clear the buffer
                System.out.print("Enter the description: ");
                String description = input.nextLine();

                // Gather the amount (positive or negative)
                int amount = 0;
                while (true) {
                    System.out.print("Enter the amount: ");
                    amount = input.nextInt();
                    if (amount == 0) {
                        System.out.println("Amount cannot be zero. Please try again.");
                    } else {
                        break;
                    }
                }

                // Add the entry and increment the entry count
                numberOfEntries = addEntry(numberOfEntries, dates, descriptions, amounts, date, description, amount);

            } else if (option.equalsIgnoreCase("L")) {
                // Display ledger
                System.out.println("\nLedger Entries:\n");
                System.out.println(getLedger(numberOfEntries, dates, descriptions, amounts));

            } else if (option.equalsIgnoreCase("C")) {
                // Display credits
                System.out.println("\nCredits:\n");
                System.out.println(getCredits(numberOfEntries, dates, descriptions, amounts));

            } else if (option.equalsIgnoreCase("D")) {
                // Display debits
                System.out.println("\nDebits:\n");
                System.out.println(getDebits(numberOfEntries, dates, descriptions, amounts));

            } else if (!option.equalsIgnoreCase("Q")) {
                System.out.println("Invalid option. Please try again.");
            }
        }

        input.close();
    }

    /**
     * Displays the menu of options to the user.
     */
    public static void displayMenu() {
        System.out.println("Ledger - Please choose an option:");
        System.out.println("E - Entry");
        System.out.println("L - Ledger");
        System.out.println("C - Credits");
        System.out.println("D - Debits");
        System.out.println("Q - Quit");
        System.out.print("Option: ");
    }
}