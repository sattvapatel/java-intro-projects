import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the LedgerEntry class, verifying constructor, getters, toString,
 * equals, compareTo, and exception handling for valid and invalid entries.
 * 
 * @author Jessica Young Schmidt
 * @author Sattva Patel
 */
public class LedgerEntryTest {

    /**
     * Tests the constructor and getter methods for a valid LedgerEntry.
     */
    @Test
    public void testConstructorAndGetters() {
        LedgerEntry entry = new LedgerEntry(1, 2, 2040, "Birthday", 100);
        LedgerDate date = new LedgerDate(1, 2, 2040);
        assertEquals(date, entry.getDate());
        assertEquals("Birthday", entry.getDescription());
        assertEquals(100, entry.getAmount());
    }

    /**
     * Tests the constructor and getter methods for additional valid LedgerEntry cases,
     * including edge years and negative amounts.
     */
    @Test
    public void testConstructorAndGettersStudent() {
        // Test with edge year 2020 and negative amount
        LedgerEntry entry1 = new LedgerEntry(1, 1, 2020, "New Year", -50);
        LedgerDate date1 = new LedgerDate(1, 1, 2020);
        assertEquals(date1, entry1.getDate(), "Date should be 01/01/2020");
        assertEquals("New Year", entry1.getDescription(), "Description should be 'New Year'");
        assertEquals(-50, entry1.getAmount(), "Amount should be -50");

        // Test with edge year 2050 and a longer description
        LedgerEntry entry2 = new LedgerEntry(12, 31, 2050, "End of Year Bonus", 1000);
        LedgerDate date2 = new LedgerDate(12, 31, 2050);
        assertEquals(date2, entry2.getDate(), "Date should be 12/31/2050");
        assertEquals("End of Year Bonus", entry2.getDescription(), "Description should be 'End of Year Bonus'");
        assertEquals(1000, entry2.getAmount(), "Amount should be 1000");
    }

    /**
     * Tests the toString method for a LedgerEntry with a specific date, description, and amount.
     */
    @Test
    public void testToString() {
        LedgerEntry entry = new LedgerEntry(1, 2, 2040, "Birthday", 100);
        assertEquals("20400102,Birthday,100", entry.toString());
    }

    /**
     * Tests the toString method for a LedgerEntry with a different date, description,
     * and a negative amount.
     */
    @Test
    public void testToStringStudent() {
        // Test with a different date and negative amount
        LedgerEntry entry = new LedgerEntry(6, 15, 2025, "Refund", -75);
        assertEquals("20250615,Refund,-75", entry.toString(), "toString should return '20250615,Refund,-75'");
    }

    /**
     * Tests the constructor for invalid inputs, expecting IllegalArgumentExceptions
     * with appropriate messages.
     */
    @Test
    public void testConstructorExceptions() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerEntry(1, 2, 2000, "Birthday", 100),
                "Constructor - invalid date");
        assertEquals("Invalid date", exception.getMessage(),
                "Testing LedgerEntry constructor exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerEntry(1, 2, 2040, null, 100),
                "Constructor - invalid description");
        assertEquals("Null description", exception.getMessage(),
                "Testing LedgerEntry constructor exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerEntry(1, 2, 2040, "", 100),
                "Constructor - invalid description");
        assertEquals("Empty or all whitespace description",
                exception.getMessage(),
                "Testing LedgerEntry constructor exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerEntry(1, 2, 2040, " \t", 100),
                "Constructor - invalid description");
        assertEquals("Empty or all whitespace description",
                exception.getMessage(),
                "Testing LedgerEntry constructor exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerEntry(1, 2, 2040, "Birthday", 0),
                "Constructor - invalid amount");
        assertEquals("Amount is zero", exception.getMessage(),
                "Testing LedgerEntry constructor exception message");
    }

    /**
     * Tests the equals and compareTo methods for same and different LedgerEntry objects,
     * comparing based on date, description, and amount.
     */
    @Test
    public void testEqualsAndCompareTo() {
        LedgerEntry entry = new LedgerEntry(1, 2, 2040, "Birthday", 100);
        LedgerEntry entry2 = new LedgerEntry(1, 2, 2040, "Birthday", 100);
        assertTrue(entry.equals(entry));
        assertTrue(entry.equals(entry2));
        assertTrue(entry2.equals(entry));
        assertEquals(0, entry.compareTo(entry2));
        assertEquals(0, entry2.compareTo(entry));

        // different amount
        LedgerEntry entry3 = new LedgerEntry(1, 2, 2040, "Birthday", 200);
        assertFalse(entry.equals(entry3));
        assertFalse(entry3.equals(entry));
        assertTrue(entry.compareTo(entry3) < 0);
        assertTrue(entry3.compareTo(entry) > 0);

        // different description
        entry3 = new LedgerEntry(1, 2, 2040, "My Birthday", 100);
        assertFalse(entry.equals(entry3));
        assertFalse(entry3.equals(entry));
        assertTrue(entry.compareTo(entry3) < 0);
        assertTrue(entry3.compareTo(entry) > 0);

        // different date
        entry3 = new LedgerEntry(1, 12, 2040, "Birthday", 100);
        assertFalse(entry.equals(entry3));
        assertFalse(entry3.equals(entry));
        assertTrue(entry.compareTo(entry3) < 0);
        assertTrue(entry3.compareTo(entry) > 0);

        assertFalse(entry.equals("Hello"));
        assertFalse(entry.equals(null));
    }
}