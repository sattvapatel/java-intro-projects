import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * A helper class for reading ledgers from files and writing ledgers to files.
 * 
 * @author Sattva Patel
 * @version 4/8/2025
 */
public class LedgerFileProcessing {

    /** Minimum number of fields required per line in input file */
    private static final int MIN_FIELDS = 3;

    /**
     * Reads a Ledger object from a CSV file.
     * The file is expected to have a header line "Date,Description,Amount,Balance",
     * followed by lines in the format "YYYYMMDD,description,amount,balance".
     * 
     * @param filepath   the path to the CSV input file
     * @param sizeLedger the size of the Ledger to create
     * @return a Ledger object with the given size, populated with entries from the file
     * @throws IllegalArgumentException if any of the following conditions are met:
     *         
     *         "Invalid filepath" if filepath is null or whitespace only
     *         "Invalid size" if sizeLedger is non-positive
     *         "Input file not found." if the file cannot be found
     *         "Input file is empty." if the file is empty
     *         "Invalid file" if a line does not have at least three elements (date, description, amount)
     *         "Invalid file" if the date or amount cannot be parsed as integers
     *         Additionally, exceptions may be thrown by LedgerEntry constructor or Ledger.addEntry:
     *         "Invalid date" if the date is invalid (e.g., year outside 2020-2050)
     *         "Null description" if the description is null
     *         "Empty or all whitespace description" if the description is empty or all whitespace
     *         "Amount is zero" if the amount is zero
     *         "Ledger is full" if the ledger cannot hold more entries
     *       
     */
    public static Ledger readLedgerFromFile(String filepath, int sizeLedger) {
        // Validate filepath
        if (filepath == null || filepath.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid filepath");
        }

        // Validate size
        if (sizeLedger <= 0) {
            throw new IllegalArgumentException("Invalid size");
        }

        // Create a new Ledger with the given size
        Ledger ledger = new Ledger(sizeLedger);

        // Use try-with-resources to ensure the Scanner is closed
        try (Scanner scanner = new Scanner(new FileInputStream(filepath))) {
            // Check if the file is empty
            if (!scanner.hasNextLine()) {
                throw new IllegalArgumentException("Input file is empty.");
            }

            // Skip the header line (expected to be "Date,Description,Amount,Balance")
            scanner.nextLine();

            // Process each line of the file
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                // Split the line into fields, using -1 to include trailing empty fields
                String[] parts = line.split(",", -1);

                // Check if the line has at least MIN_FIELDS (3) elements
                if (parts.length < MIN_FIELDS) {
                    throw new IllegalArgumentException("Invalid file");
                }

                // Extract and trim the date, description, and amount
                String dateStr = parts[0].trim();
                String description = parts[1].trim();
                String amountStr = parts[2].trim();

                // Parse the date as an integer (expected format: YYYYMMDD)
                int dateInt;
                try {
                    dateInt = Integer.parseInt(dateStr);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid file");
                }

                // Parse the amount as an integer
                int amount;
                try {
                    amount = Integer.parseInt(amountStr);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid file");
                }

                // Extract year, month, and day from the date (YYYYMMDD)
                int year = dateInt / 10000;
                int month = (dateInt / 100) % 100;
                int day = dateInt % 100;

                // Add the entry to the ledger
                // This may throw exceptions like "Invalid date", "Null description", etc.
                ledger.addEntry(month, day, year, description, amount);
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Input file not found.");
        } catch (IllegalArgumentException e) {
            throw e; // Re-throw exceptions from LedgerEntry or Ledger.addEntry
        }

        return ledger;
    }

    /**
     * Writes a Ledger object to a CSV file.
     * The file will have a header line "Date,Description,Amount,Balance",
     * followed by lines in the format "YYYYMMDD,description,amount,balance".
     * 
     * @param filepath the path to the output CSV file
     * @param ledger   the Ledger to write
     * @throws IllegalArgumentException if any of the following conditions are met:
     *         "Invalid filepath" if filepath is null or whitespace only
     *         "null ledger" if ledger is null
     *         "Output file already exists." if the output file already exists
     *         "Unable to write to file." if an I/O error occurs while writing
     *        
     */
    public static void writeLedgerToFile(String filepath, Ledger ledger) {
        // Validate filepath
        if (filepath == null || filepath.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid filepath");
        }

        // Validate ledger
        if (ledger == null) {
            throw new IllegalArgumentException("null ledger");
        }

        // Check if the file already exists
        try {
            FileInputStream check = new FileInputStream(filepath);
            check.close();
            throw new IllegalArgumentException("Output file already exists.");
        } catch (IOException e) {
            // Expected: file doesn't exist, we can proceed
        }

        // Write the ledger to the file
        try {
            FileOutputStream fos = new FileOutputStream(filepath);
            PrintWriter writer = new PrintWriter(fos);

            // Use ledger.toString() to write the entire ledger in the correct format
            writer.print(ledger.toString());

            writer.close();
        } catch (IOException e) {
            throw new IllegalArgumentException("Unable to write to file.");
        }
    }
}