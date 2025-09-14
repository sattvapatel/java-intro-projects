/**
 * Represents a date in the ledger system.
 * @author Sattva Patel
 * @version 4/8/2025
 */


public class LedgerDate implements Comparable<LedgerDate> {

    /** Minimum allowed year. */
    public static final int MIN_YEAR = 2020;

    /** Maximum allowed year. */
    public static final int MAX_YEAR = 2050;

    /** Date stored as YYYYMMDD */
    private int date;

    /**
     * Constructs a LedgerDate from month, day, and year.
     * 
     * @param month the month
     * @param day the day
     * @param year the year
     * @throws IllegalArgumentException if date is invalid
     */
    public LedgerDate(int month, int day, int year) {
        if (year < MIN_YEAR || year > MAX_YEAR || month < 1 || month > 12 || day < 1) {
            throw new IllegalArgumentException("Invalid date");
        }

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        // February in a leap year
        if (month == 2 && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)) {
            daysInMonth[1] = 29;
        }

        if (day > daysInMonth[month - 1]) {
            throw new IllegalArgumentException("Invalid date");
        }

        this.date = year * 10000 + month * 100 + day;
    }

    /**
     * Returns the full integer date in YYYYMMDD format.
     * @return date as an integer
     */
    public int getDate() {
        return date;
    }

    /**
     * Returns the month portion of the date.
     * @return month
     */
    public int getMonth() {
        return (date / 100) % 100;
    }

    /**
     * Returns the day portion of the date.
     * @return day
     */
    public int getDay() {
        return date % 100;
    }

    /**
     * Returns the year portion of the date.
     * @return year
     */
    public int getYear() {
        return date / 10000;
    }

    /**
     * Returns string representation in MM/DD/YYYY format.
     * @return formatted date
     */
    public String toString() {
        return String.format("%02d/%02d/%04d", getMonth(), getDay(), getYear());
    }

    /**
     * Returns whether this date is equal to another.
     * @param o other object
     * @return true if equal, false otherwise
     */
    public boolean equals(Object o) {
        if (!(o instanceof LedgerDate)) {
            return false;
        }
        return this.date == ((LedgerDate) o).date;
    }

    /**
     * Used for sorting LedgerDate objects by date.
     * DO NOT CHANGE THIS METHOD.
     * 
     * @param o The LedgerDate to compare with
     * @return negative if this < o, positive if this > o, 0 if equal
     */
    @Override
    public int compareTo(LedgerDate o) {
        return this.date - o.date;
    }
}
