import java.util.Arrays;
import java.util.Comparator;

/**
 * Represents a ledger of financial entries.
 * @author Sattva Patel
 * @version 4/8/2025
 */
public class Ledger {

    /** Comparator used to sort LedgerEntry objects */
    private static Comparator<LedgerEntry> entryCompWithNull = new Comparator<LedgerEntry>() {
        @Override
        public int compare(LedgerEntry o1, LedgerEntry o2) {
            if (o1 == null && o2 == null) return 0;
            if (o1 == null) return 1;
            if (o2 == null) return -1;
            return o1.compareTo(o2);
        }
    };

    /** Default max size for a Ledger */
    public static final int DEFAULT_MAX_SIZE = 30;

    /** Maximum number of entries allowed in ledger */
    private int size;

    /** Number of entries currently in ledger */
    private int numEntries;

    /** Array of ledger entries */
    private LedgerEntry[] entries;

    /** Array of balances after each entry */
    private int[] balances;

    /** Running total balance */
    private int balance;

    /**
     * Default constructor — uses default size.
     */
    public Ledger() {
        this.size = DEFAULT_MAX_SIZE;
        this.entries = new LedgerEntry[size];
        this.balances = new int[size];
        this.numEntries = 0;
        this.balance = 0;
    }

    /**
     * Constructs a Ledger with given size.
     * 
     * @param size number of entries allowed
     * @throws IllegalArgumentException if size <= 0 with message "Invalid size"
     */
    public Ledger(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Invalid size");
        }
        this.size = size;
        this.entries = new LedgerEntry[size];
        this.balances = new int[size];
        this.numEntries = 0;
        this.balance = 0;
    }

    /**
     * Checks if the ledger is full.
     * @return true if the number of entries equals the size, false otherwise
     */
    public boolean isFull() {
        return numEntries == size;
    }

    /**
     * Gets the maximum size of the ledger.
     * @return the maximum number of entries allowed
     */
    public int getSize() {
        return size;
    }

    /**
     * Gets the current number of entries in the ledger.
     * @return the number of entries
     */
    public int getNumEntries() {
        return numEntries;
    }

    /**
     * Gets the current balance of the ledger.
     * @return the running total balance
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Gets the description of the entry at the specified index.
     * @param i the index of the entry
     * @return the description of the entry
     * @throws IllegalArgumentException if index is negative or >= numEntries with message "Invalid index"
     */
    public String getDescriptionAt(int i) {
        if (i < 0 || i >= numEntries) {
            throw new IllegalArgumentException("Invalid index");
        }
        return entries[i].getDescription();
    }

    /**
     * Gets the date of the entry at the specified index.
     * @param i the index of the entry
     * @return the date of the entry
     * @throws IllegalArgumentException if index is negative or >= numEntries with message "Invalid index"
     */
    public LedgerDate getDateAt(int i) {
        if (i < 0 || i >= numEntries) {
            throw new IllegalArgumentException("Invalid index");
        }
        return entries[i].getDate();
    }

    /**
     * Gets the amount of the entry at the specified index.
     * @param i the index of the entry
     * @return the amount of the entry
     * @throws IllegalArgumentException if index is negative or >= numEntries with message "Invalid index"
     */
    public int getAmountAt(int i) {
        if (i < 0 || i >= numEntries) {
            throw new IllegalArgumentException("Invalid index");
        }
        return entries[i].getAmount();
    }

    /**
     * Gets the balance after the entry at the specified index.
     * @param i the index of the entry
     * @return the balance after the entry
     * @throws IllegalArgumentException if index is negative or >= numEntries with message "Invalid index"
     */
    public int getBalanceAt(int i) {
        if (i < 0 || i >= numEntries) {
            throw new IllegalArgumentException("Invalid index");
        }
        return balances[i];
    }

    /**
     * Sorts the array of entries and updates the balance and balances array.
     */
    private void sort() {
        Arrays.sort(entries, entryCompWithNull);
        balance = 0;
        for (int i = 0; i < numEntries; i++) {
            balance += entries[i].getAmount();
            balances[i] = balance;
        }
    }

    /**
     * Adds the given entry to the ledger and sorts the entries.
     * @param entry the LedgerEntry to add
     * @throws IllegalArgumentException if entry is null with message "Null entry"
     * @throws IllegalArgumentException if ledger is full with message "Ledger is full"
     */
    public void addEntry(LedgerEntry entry) {
        // Fix: Check for null before checking if full
        if (entry == null) {
            throw new IllegalArgumentException("Null entry");
        }
        if (isFull()) {
            throw new IllegalArgumentException("Ledger is full");
        }
        entries[numEntries++] = entry;
        sort();
    }

    /**
     * Adds an entry with the given date, description, and amount to the ledger and sorts the entries.
     * @param month the month of the entry
     * @param day the day of the entry
     * @param year the year of the entry
     * @param description the description of the entry
     * @param amount the amount of the entry
     * @throws IllegalArgumentException if the date is invalid with message "Invalid date"
     * @throws IllegalArgumentException if description is null with message "Null description"
     * @throws IllegalArgumentException if description is empty or all whitespace with message "Empty or all whitespace description"
     * @throws IllegalArgumentException if amount is zero with message "Amount is zero"
     * @throws IllegalArgumentException if ledger is full with message "Ledger is full"
     */
    public void addEntry(int month, int day, int year, String description, int amount) {
        if (isFull()) {
            throw new IllegalArgumentException("Ledger is full");
        }
        LedgerEntry entry = new LedgerEntry(month, day, year, description, amount);
        addEntry(entry);
    }

    /**
     * Returns a new ledger containing only the credit entries (positive amounts) from this ledger.
     * @return a ledger with credit entries
     */
    public Ledger getCredits() {
        Ledger credits = new Ledger(size);
        for (int i = 0; i < numEntries; i++) {
            if (entries[i].getAmount() > 0) {
                credits.addEntry(entries[i]);
            }
        }
        return credits;
    }

    /**
     * Returns a new ledger containing only the debit entries (negative amounts) from this ledger.
     * @return a ledger with debit entries
     */
    public Ledger getDebits() {
        Ledger debits = new Ledger(size);
        for (int i = 0; i < numEntries; i++) {
            if (entries[i].getAmount() < 0) {
                debits.addEntry(entries[i]);
            }
        }
        return debits;
    }

    /**
     * Returns a new ledger containing entries within the specified date range (inclusive).
     * @param start the start date
     * @param end the end date
     * @return a ledger with entries in the date range
     * @throws IllegalArgumentException if either date is null with message "Null date"
     */
    public Ledger getDateRange(LedgerDate start, LedgerDate end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Null date");
        }
        Ledger range = new Ledger(size);
        for (int i = 0; i < numEntries; i++) {
            LedgerDate date = entries[i].getDate();
            if (date.compareTo(start) >= 0 && date.compareTo(end) <= 0) {
                range.addEntry(entries[i]);
            }
        }
        return range;
    }

    /**
     * Returns a string representation of the ledger in CSV format.
     * The first line is "Date,Description,Amount,Balance", followed by a line for each entry
     * in the format "YYYYMMDD,description,amount,balance".
     * @return the string representation of the ledger
     */
    public String toString() {
        String result = "Date,Description,Amount,Balance\n";
        for (int i = 0; i < numEntries; i++) {
            // Fix: Use entries[i].toString() to get YYYYMMDD,description,amount
            result += entries[i].toString() + "," + balances[i] + "\n";
        }
        // Fix: Remove trim() to preserve trailing newline
        return result;
    }

    /**
     * Checks if this ledger is equal to another object.
     * Two ledgers are equal if they have the same size, number of entries, entries, and balances.
     * @param o the object to compare with
     * @return true if equal, false otherwise
     */
    public boolean equals(Object o) {
        if (!(o instanceof Ledger)) {
            return false;
        }
        Ledger other = (Ledger) o;
        if (this.size != other.size || this.numEntries != other.numEntries || this.balance != other.balance) {
            return false;
        }
        for (int i = 0; i < numEntries; i++) {
            if (!this.entries[i].equals(other.entries[i]) || this.balances[i] != other.balances[i]) {
                return false;
            }
        }
        return true;
    }
}
