/**
 * Represents an entry in the ledger system.
 * @author Sattva Patel
 * @version 4/8/2025
 */
public class LedgerEntry implements Comparable<LedgerEntry> {

    /** Date of the entry */
    private LedgerDate date;

    /** Description of the entry */
    private String description;

    /** Non-zero amount of the entry */
    private int amount;

    /**
     * Constructs a LedgerEntry with date, description, and amount.
     * 
     * @param month the month
     * @param day the day
     * @param year the year
     * @param description the description (trimmed, non-empty)
     * @param amount the amount (non-zero)
     * @throws IllegalArgumentException if any input is invalid
     */
    public LedgerEntry(int month, int day, int year, String description, int amount) {
        if (description == null) {
            throw new IllegalArgumentException("Null description");
        }
        String trimmedDesc = description.trim();
        if (trimmedDesc.isEmpty()) {
            throw new IllegalArgumentException("Empty or all whitespace description");
        }
        if (amount == 0) {
            throw new IllegalArgumentException("Amount is zero");
        }

        // May throw IllegalArgumentException("Invalid date")
        this.date = new LedgerDate(month, day, year);
        this.description = trimmedDesc;
        this.amount = amount;
    }

    /**
     * Returns the date of the entry.
     * @return LedgerDate object
     */
    public LedgerDate getDate() {
        return date;
    }

    /**
     * Returns the description of the entry.
     * @return description string
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the amount of the entry.
     * @return amount
     */
    public int getAmount() {
        return amount;
    }

    /**
     * Returns a string representation in the format:
     * YYYYMMDD,description,amount
     * @return string version of entry
     */
    public String toString() {
        return String.format("%d,%s,%d", date.getDate(), description, amount);
    }

    /**
     * Checks if two LedgerEntry objects are equal.
     * @param o other object
     * @return true if equal, false otherwise
     */
    public boolean equals(Object o) {
        if (!(o instanceof LedgerEntry)) {
            return false;
        }
        LedgerEntry other = (LedgerEntry) o;
        return this.date.equals(other.date)
            && this.description.equals(other.description)
            && this.amount == other.amount;
    }

    /**
     * Used for sorting LedgerEntry objects.
     * DO NOT CHANGE THIS METHOD.
     * 
     * @param o The LedgerEntry to compare with
     * @return negative if this < o, positive if this > o, 0 if equal
     */
    @Override
    public int compareTo(LedgerEntry o) {
        if (this.equals(o)) {
            return 0;
        }
        if (!this.date.equals(o.date)) {
            return this.date.compareTo(o.date);
        }
        if (!this.description.equals(o.description)) {
            return this.description.compareTo(o.description);
        }
        return this.amount - o.amount;
    }
}

