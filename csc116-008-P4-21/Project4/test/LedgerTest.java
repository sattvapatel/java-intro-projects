import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Ledger class, verifying constructors, entry management,
 * sorting, balances, and filtering methods, along with exception handling.
 * 
 * @author Jessica Young Schmidt
 * @author Sattva Patel
 */
public class LedgerTest {

    /** Ledger instance used for testing, initialized before each test. */
    private Ledger ledger;

    /**
     * Sets up a new Ledger instance before each test method.
     */
    @BeforeEach
    public void setUp() {
        ledger = new Ledger();
    }

    /**
     * Tests the public constant DEFAULT_MAX_SIZE.
     */
    @Test
    public void testPublicConstant() {
        assertEquals(30, Ledger.DEFAULT_MAX_SIZE);
    }

    /**
     * Tests the no-parameter constructor, verifying initial state with no entries
     * and default size.
     */
    @Test
    public void testConstructorNoParameters() {
        // checks that no entries and default values
        assertEquals(0, ledger.getNumEntries());
        assertEquals(30, ledger.getSize());
        assertEquals(0, ledger.getBalance());
        assertEquals("Date,Description,Amount,Balance\n", ledger.toString());
    }

    /**
     * Tests the one-parameter constructor, verifying a ledger with a specified size.
     */
    @Test
    public void testConstructorOneParameterStudent() {
        // Test with a smaller size (10)
        Ledger customLedger = new Ledger(10);
        assertEquals(0, customLedger.getNumEntries(), "Number of entries should be 0");
        assertEquals(10, customLedger.getSize(), "Size should be 10");
        assertEquals(0, customLedger.getBalance(), "Balance should be 0");
        assertEquals("Date,Description,Amount,Balance\n", customLedger.toString(),
                "toString should return header only");
    }

    /**
     * Tests the equals method for ledgers with no entries and different sizes.
     */
    @Test
    public void testEquals() {
        Ledger b = new Ledger(30);
        // Different size so c and ledger will never be equal
        Ledger c = new Ledger(10);
        assertTrue(ledger.equals(b));
        assertFalse(ledger.equals(c));
        assertTrue(b.equals(ledger));
        assertTrue(ledger.equals(ledger));
        assertFalse(ledger.equals(c));

        ledger.addEntry(3, 3, 2033, "Dinner out", -100);
        assertFalse(ledger.equals(b));
        assertFalse(ledger.equals(c));

        b.addEntry(3, 3, 2033, "Dinner out", -100);
        c.addEntry(3, 3, 2033, "Dinner out", -100);
        assertTrue(ledger.equals(b));
        assertFalse(ledger.equals(c));

        assertFalse(ledger.equals(null));
        assertFalse(ledger.equals("CSC"));
    }

    /**
     * Tests the equals method for ledgers with multiple entries, comparing equal
     * and unequal cases.
     */
    @Test
    public void testEqualsMultipleEntriesStudent() {
        // Create two ledgers with the same size and entries
        Ledger ledger1 = new Ledger(30);
        Ledger ledger2 = new Ledger(30);
        
        // Add the same three entries to both
        ledger1.addEntry(1, 1, 2025, "Gift", 50);
        ledger1.addEntry(3, 3, 2033, "Dinner out", -100);
        ledger1.addEntry(3, 3, 2033, "Refund", 30);
        
        ledger2.addEntry(1, 1, 2025, "Gift", 50);
        ledger2.addEntry(3, 3, 2033, "Dinner out", -100);
        ledger2.addEntry(3, 3, 2033, "Refund", 30);
        
        assertTrue(ledger1.equals(ledger2), "Ledgers with same entries should be equal");
        assertTrue(ledger2.equals(ledger1), "Ledgers with same entries should be equal (symmetric)");
        
        // Add a different entry to ledger2
        Ledger ledger3 = new Ledger(30);
        ledger3.addEntry(1, 1, 2025, "Gift", 50);
        ledger3.addEntry(3, 3, 2033, "Dinner out", -100);
        ledger3.addEntry(3, 3, 2033, "Refund", 40); // Different amount
        
        assertFalse(ledger1.equals(ledger3), "Ledgers with different entries should not be equal");
    }

    /**
     * Tests the isFull method for a ledger with varying numbers of entries.
     */
    @Test
    public void testIsFull() {
        ledger = new Ledger(2);
        assertFalse(ledger.isFull(),
                "Test empty ledger with size 2 - not full");
        ledger.addEntry(3, 3, 2033, "Dinner out", -100);
        assertFalse(ledger.isFull(),
                "Test ledger with size 2 and one entry - not full");
        ledger.addEntry(4, 3, 2033, "Dinner out", -100);
        assertTrue(ledger.isFull(),
                "Test ledger with size 2 and two entries - full");
    }

    /**
     * Tests adding two entries to a ledger, verifying sorting and balance updates.
     */
    @Test
    public void testAddEntryTwoEntries() {
        // add first entry
        ledger.addEntry(3, 3, 2033, "Dinner out", -100);
        assertEquals(1, ledger.getNumEntries());
        assertEquals(30, ledger.getSize());
        assertEquals(-100, ledger.getBalance());
        assertEquals("Date,Description,Amount,Balance\n"
                + "20330303,Dinner out,-100,-100\n", ledger.toString());

        // add second entry that would be sorted after first
        ledger.addEntry(3, 3, 2033, "Dinner out - friend's portion", 30);
        assertEquals(2, ledger.getNumEntries());
        assertEquals(30, ledger.getSize());
        assertEquals(-70, ledger.getBalance());
        assertEquals(
                "Date,Description,Amount,Balance\n"
                        + "20330303,Dinner out,-100,-100\n"
                        + "20330303,Dinner out - friend's portion,30,-70\n",
                ledger.toString());
    }

    /**
     * Tests adding three entries to a ledger, verifying sorting by date and description,
     * and correct balance updates.
     */
    @Test
    public void testAddEntryThreeEntriesStudent() {
        // Add three entries with different dates and descriptions
        ledger.addEntry(1, 1, 2025, "Gift", 50);
        assertEquals(1, ledger.getNumEntries(), "Number of entries should be 1");
        assertEquals(30, ledger.getSize(), "Size should be 30");
        assertEquals(50, ledger.getBalance(), "Balance should be 50");
        assertEquals("Date,Description,Amount,Balance\n"
                + "20250101,Gift,50,50\n", ledger.toString());

        ledger.addEntry(3, 3, 2033, "Dinner out", -100);
        assertEquals(2, ledger.getNumEntries(), "Number of entries should be 2");
        assertEquals(30, ledger.getSize(), "Size should be 30");
        assertEquals(-50, ledger.getBalance(), "Balance should be -50");
        assertEquals("Date,Description,Amount,Balance\n"
                + "20250101,Gift,50,50\n"
                + "20330303,Dinner out,-100,-50\n", ledger.toString());

        ledger.addEntry(2, 15, 2030, "Refund", 30);
        assertEquals(3, ledger.getNumEntries(), "Number of entries should be 3");
        assertEquals(30, ledger.getSize(), "Size should be 30");
        assertEquals(-20, ledger.getBalance(), "Balance should be -20");
        assertEquals("Date,Description,Amount,Balance\n"
                + "20250101,Gift,50,50\n"
                + "20300215,Refund,30,80\n"
                + "20330303,Dinner out,-100,-20\n", ledger.toString());
    }

    /**
     * Tests the getDateAt, getDescriptionAt, getAmountAt, and getBalanceAt methods
     * for a ledger with two entries.
     */
    @Test
    public void testGetAtMethodsWithTwoEntries() {
        ledger.addEntry(3, 3, 2033, "Dinner out", -100);
        ledger.addEntry(3, 1, 2033, "Dinner out - friend's portion", 30);

        assertEquals(new LedgerDate(3, 1, 2033), ledger.getDateAt(0),
                "Get date at index 0");
        assertEquals("Dinner out - friend's portion",
                ledger.getDescriptionAt(0), "Get description at index 0");
        assertEquals(30, ledger.getAmountAt(0), "Get amount at index 0");
        assertEquals(30, ledger.getBalanceAt(0), "Get balance at index 0");
    }

    /**
     * Tests the getDateAt, getDescriptionAt, getAmountAt, and getBalanceAt methods
     * for a ledger with three entries, verifying all fields at each index.
     */
    @Test
    public void testGetAtMethodsWithThreeEntriesStudent() {
        // Add three entries, ensuring they sort by date
        ledger.addEntry(1, 1, 2025, "Gift", 50);
        ledger.addEntry(2, 15, 2030, "Refund", 30);
        ledger.addEntry(3, 3, 2033, "Dinner out", -100);

        // Index 0: 2025-01-01, Gift, 50, balance 50
        assertEquals(new LedgerDate(1, 1, 2025), ledger.getDateAt(0),
                "Get date at index 0");
        assertEquals("Gift", ledger.getDescriptionAt(0),
                "Get description at index 0");
        assertEquals(50, ledger.getAmountAt(0),
                "Get amount at index 0");
        assertEquals(50, ledger.getBalanceAt(0),
                "Get balance at index 0");

        // Index 1: 2030-02-15, Refund, 30, balance 80
        assertEquals(new LedgerDate(2, 15, 2030), ledger.getDateAt(1),
                "Get date at index 1");
        assertEquals("Refund", ledger.getDescriptionAt(1),
                "Get description at index 1");
        assertEquals(30, ledger.getAmountAt(1),
                "Get amount at index 1");
        assertEquals(80, ledger.getBalanceAt(1),
                "Get balance at index 1");

        // Index 2: 2033-03-03, Dinner out, -100, balance -20
        assertEquals(new LedgerDate(3, 3, 2033), ledger.getDateAt(2),
                "Get date at index 2");
        assertEquals("Dinner out", ledger.getDescriptionAt(2),
                "Get description at index 2");
        assertEquals(-100, ledger.getAmountAt(2),
                "Get amount at index 2");
        assertEquals(-20, ledger.getBalanceAt(2),
                "Get balance at index 2");
    }

    /**
     * Tests the getCredits method, verifying it returns a ledger with only positive-amount entries.
     */
    @Test
    public void testGetCredits() {
        ledger.addEntry(3, 3, 2033, "Dinner out", -100);
        ledger.addEntry(3, 3, 2033, "Dinner out - friend's portion", 30);
        ledger.addEntry(1, 1, 2023, "Gift", 50);
        assertEquals(
                "Date,Description,Amount,Balance\n" + "20230101,Gift,50,50\n"
                        + "20330303,Dinner out,-100,-50\n"
                        + "20330303,Dinner out - friend's portion,30,-20\n",
                ledger.toString());

        Ledger credits = ledger.getCredits();
        assertEquals(2, credits.getNumEntries());
        assertEquals(30, credits.getSize());
        assertEquals(80, credits.getBalance());
        assertEquals(
                "Date,Description,Amount,Balance\n" + "20230101,Gift,50,50\n"
                        + "20330303,Dinner out - friend's portion,30,80\n",
                credits.toString());
    }

    /**
     * Tests the getDebits method, verifying it returns a ledger with only negative-amount entries.
     */
    @Test
    public void testGetDebits() {
        ledger.addEntry(3, 3, 2033, "Dinner out", -100);
        ledger.addEntry(3, 3, 2033, "Dinner out - friend's portion", 30);
        ledger.addEntry(1, 1, 2023, "Gift", 50);
        assertEquals(
                "Date,Description,Amount,Balance\n" + "20230101,Gift,50,50\n"
                        + "20330303,Dinner out,-100,-50\n"
                        + "20330303,Dinner out - friend's portion,30,-20\n",
                ledger.toString());

        Ledger debits = ledger.getDebits();
        assertEquals(1, debits.getNumEntries());
        assertEquals(30, debits.getSize());
        assertEquals(-100, debits.getBalance());
        assertEquals("Date,Description,Amount,Balance\n"
                + "20330303,Dinner out,-100,-100\n", debits.toString());
    }

    /**
     * Tests the getDateRange method, verifying it returns a ledger with entries
     * within the specified date range.
     */
    @Test
    public void testGetRange() {
        ledger.addEntry(3, 3, 2033, "Dinner out", -100);
        ledger.addEntry(3, 3, 2033, "Dinner out - friend's portion", 30);
        ledger.addEntry(1, 1, 2023, "Gift", 50);
        assertEquals(
                "Date,Description,Amount,Balance\n" + "20230101,Gift,50,50\n"
                        + "20330303,Dinner out,-100,-50\n"
                        + "20330303,Dinner out - friend's portion,30,-20\n",
                ledger.toString());

        Ledger range = ledger.getDateRange(new LedgerDate(12, 10, 2022),
                new LedgerDate(3, 4, 2033));
        assertEquals(3, range.getNumEntries());
        assertEquals(30, range.getSize());
        assertEquals(-20, range.getBalance());
        assertEquals(
                "Date,Description,Amount,Balance\n" + "20230101,Gift,50,50\n"
                        + "20330303,Dinner out,-100,-50\n"
                        + "20330303,Dinner out - friend's portion,30,-20\n",
                range.toString());

        range = ledger.getDateRange(new LedgerDate(2, 28, 2033),
                new LedgerDate(3, 3, 2033));
        assertEquals(2, range.getNumEntries());
        assertEquals(30, range.getSize());
        assertEquals(-70, range.getBalance());
        assertEquals(
                "Date,Description,Amount,Balance\n"
                        + "20330303,Dinner out,-100,-100\n"
                        + "20330303,Dinner out - friend's portion,30,-70\n",
                range.toString());
    }

    /**
     * Tests various methods for exception handling, including invalid constructor inputs,
     * invalid indices, null entries, full ledger, and invalid date ranges.
     */
    @Test
    public void testForExceptions() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> new Ledger(-116),
                "constructor with non-positive constructor");
        assertEquals("Invalid size", exception.getMessage(),
                "Testing Ledger constructor exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> new Ledger(0),
                "constructor with non-positive constructor");
        assertEquals("Invalid size", exception.getMessage(),
                "Testing Ledger constructor exception message");

        ledger = new Ledger(1);
        ledger.addEntry(3, 3, 2033, "Dinner out", -100);
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getDescriptionAt(-1), "Checking index");
        assertEquals("Invalid index", exception.getMessage(),
                "Testing index exception message");
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getDescriptionAt(1), "Checking index");
        assertEquals("Invalid index", exception.getMessage(),
                "Testing index exception message");
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getDateAt(-1), "Checking index");
        assertEquals("Invalid index", exception.getMessage(),
                "Testing index exception message");
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getDateAt(1), "Checking index");
        assertEquals("Invalid index", exception.getMessage(),
                "Testing index exception message");
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getAmountAt(-1), "Checking index");
        assertEquals("Invalid index", exception.getMessage(),
                "Testing index exception message");
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getAmountAt(1), "Checking index");
        assertEquals("Invalid index", exception.getMessage(),
                "Testing index exception message");
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getBalanceAt(-1), "Checking index");
        assertEquals("Invalid index", exception.getMessage(),
                "Testing index exception message");
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getBalanceAt(1), "Checking index");
        assertEquals("Invalid index", exception.getMessage(),
                "Testing index exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.addEntry(null), "Checking null entry");
        assertEquals("Null entry", exception.getMessage(),
                "Testing null entry exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.addEntry(3, 4, 2033, "Dinner out", -100),
                "Checking full ledger when adding");
        assertEquals("Ledger is full", exception.getMessage(),
                "Testing full ledger when adding entry exception message");

        ledger = new Ledger(20);
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.addEntry(1, 2, 2000, "Birthday", 100),
                "addEntry invalid date");
        assertEquals("Invalid date", exception.getMessage(),
                "Testing addEntry exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.addEntry(1, 2, 2040, null, 100),
                "addEntry invalid description");
        assertEquals("Null description", exception.getMessage(),
                "Testing addEntry exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.addEntry(1, 2, 2040, "", 100),
                "addEntry invalid description");
        assertEquals("Empty or all whitespace description",
                exception.getMessage(), "Testing addEntry exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.addEntry(1, 2, 2040, " \t", 100),
                "addEntry invalid description");
        assertEquals("Empty or all whitespace description",
                exception.getMessage(), "Testing addEntry exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.addEntry(1, 2, 2040, "Birthday", 0),
                "addEntry invalid amount");
        assertEquals("Amount is zero", exception.getMessage(),
                "Testing addEntry exception message");

        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getDateRange(null, new LedgerDate(1, 2, 2025)),
                "null date in range");
        assertEquals("Null date", exception.getMessage(),
                "Testing getDateRange exception message");
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getDateRange(new LedgerDate(1, 2, 2025), null),
                "null date in range");
        assertEquals("Null date", exception.getMessage(),
                "Testing getDateRange exception message");
        exception = assertThrows(IllegalArgumentException.class,
                () -> ledger.getDateRange(null, null), "null date in range");
        assertEquals("Null date", exception.getMessage(),
                "Testing getDateRange exception message");
    }
}
