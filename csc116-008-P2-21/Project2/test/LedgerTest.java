import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.*;

/**
 * This is a test program for the Ledger class. It checks if all the methods in the Ledger class
 * work correctly by testing them with different inputs. It also checks if the program handles
 * errors properly, like when someone tries to add invalid data.
 *
 * @author Suzanne Balik
 * @author Michelle Glatz
 * @author Sattva Patel
 */
public class LedgerTest {

    // These are some test data we'll use to check the Ledger methods.
    // They include dates, descriptions, and amounts for ledger entries.

    /** Partially full array of dates for testing. */
    public static final String[] DATES = {"03/01/2025", 
                                          "03/15/2025", 
                                          "03/10/2025", 
                                          "03/24/2025", 
                                          "03/15/2025", 
                                          "03/20/2025", null, null, null};

    /** Partially full array of descriptions for testing. */
    public static final String[] DESCRIPTIONS = {"Checking balance",
                                                 "Paycheck","Rent", 
                                                 "Birthday gift", 
                                                 "Car payment", 
                                                 "Groceries", null, null, null}; 

    /** Partially full array of amounts for testing. */
    public static final int[] AMOUNTS = {3100, 720, -1200, 100, -425, -150, 0, 0, 0};

    /**
     * Tests if the year 2024 is correctly identified as a leap year.
     */
    @Test
    public void testIsLeapYear2024() {
        assertTrue(Ledger.isLeapYear(2024), "Ledger.isLeapYear(2024)");
    }

    /**
     * Tests if the year 2000 is correctly identified as a leap year.
     */
    @Test
    public void testIsLeapYear2000() {
        assertTrue(Ledger.isLeapYear(2000), "Ledger.isLeapYear(2000)");
    }

    /**
     * Tests if the year 2025 is correctly identified as NOT a leap year.
     */
    @Test
    public void testIsLeapYear2025() {
        assertFalse(Ledger.isLeapYear(2025), "Ledger.isLeapYear(2025)");
    }

    /**
     * Tests if the year 2600 is correctly identified as NOT a leap year.
     */
    @Test
    public void testIsLeapYear2600() {
        assertFalse(Ledger.isLeapYear(2600), "Ledger.isLeapYear(2600)");
    }

    /**
     * Tests adding an entry to an empty ledger.
     */
    @Test
    public void testAddEntryEmptyLedger() {
        String[] dates = {null, null, null};
        String[] descriptions = {null, null, null};
        int[] amounts = {0, 0, 0};
        String date = "01/01/2025";
        String description = "Phone bill";
        int amount = -45;

        int actual = Ledger.addEntry(0, dates, descriptions, amounts,
                                        date, description, amount);   

        assertEquals(1, actual, "Ledger.addEntry to empty ledger");
        String expected = "01/01/2025 Phone bill              -45    -45\n";
        String ledger = Ledger.getLedger(1, dates, descriptions, amounts);              
        assertEquals(expected, ledger, 
                     "Ledger.getLedger after addEntry");
    }

    /**
     * Tests adding an entry to a ledger that already has one entry.
     */
    @Test
    public void testAddEntryFinalEntry() {
        String[] dates = {"01/01/2025", null};
        String[] descriptions = {"Phone bill", null};
        int[] amounts = {-45, 0};
        String date = "01/06/2025";
        String description = "Purchase return";
        int amount = 300;

        int actual = Ledger.addEntry(1, dates, descriptions, amounts,
                                        date, description, amount);   

        assertEquals(2, actual, "Ledger.addEntry that fills up ledger");
        String expected = "01/01/2025 Phone bill              -45    -45\n" +
                          "01/06/2025 Purchase return         300    255\n";
        String ledger = Ledger.getLedger(2, dates, descriptions, amounts);              
        assertEquals(expected, ledger, 
                     "Ledger.getLedger after addEntry");
    }

    /**
     * Tests adding an entry to the next available position in the ledger.
     */
    @Test
    public void testAddEntryToNextAvailablePosition() {
        String[] dates = {"01/01/2025", "01/06/2025", null};
        String[] descriptions = {"Phone bill", "Purchase return", null};
        int[] amounts = {-45, 300, 0};
        String date = "01/03/2025";
        String description = "Utilities payment";
        int amount = -100;

        int actual = Ledger.addEntry(2, dates, descriptions, amounts, date, description, amount);

        assertEquals(3, actual, "Ledger.addEntry to next available position");

        String expected = "01/01/2025 Phone bill              -45    -45\n" +
                      "01/06/2025 Purchase return         300    255\n" +
                      "01/03/2025 Utilities payment      -100   155\n";
        String ledger = Ledger.getLedger(3, dates, descriptions, amounts);
        assertEquals(expected, ledger, "Ledger.getLedger after adding new entry to the next available position");
    }

    /**
     * Tests getting the ledger when it's not full.
     */
    @Test
    public void testGetLedgerNotFull() {
        String actual = Ledger.getLedger(6, DATES, DESCRIPTIONS, AMOUNTS);
        String expected = "03/01/2025 Checking balance       3100   3100\n" +
                          "03/15/2025 Paycheck                720   3820\n" +
                          "03/10/2025 Rent                  -1200   2620\n" +
                          "03/24/2025 Birthday gift           100   2720\n" +
                          "03/15/2025 Car payment            -425   2295\n" +
                          "03/20/2025 Groceries              -150   2145\n";

        assertEquals(expected, actual,
                     "Ledger.getLedger when arrays not full");
    }

    /**
     * Tests getting the ledger when no entries have been added.
     */
    @Test
    public void testGetLedgerNoEntries() {
        String actual = Ledger.getLedger(0, DATES, DESCRIPTIONS, AMOUNTS);
        String expected = "";

        assertEquals(expected, actual, 
                     "Ledger.getLedger when no entries have been added");
    }

    /**
     * Tests getting the ledger when it's full.
     */
    @Test
    public void testGetLedgerFullLedger() {
        String actual = Ledger.getLedger(6, DATES, DESCRIPTIONS, AMOUNTS);
        String expected = "03/01/2025 Checking balance       3100   3100\n" +
                      "03/15/2025 Paycheck                720   3820\n" +
                      "03/10/2025 Rent                  -1200   2620\n" +
                      "03/24/2025 Birthday gift           100   2720\n" +
                      "03/15/2025 Car payment            -425   2295\n" +
                      "03/20/2025 Groceries              -150   2145\n";

        assertEquals(expected, actual, "Ledger.getLedger when arrays are full");
    }

    /**
     * Tests getting debit entries when the ledger is not full.
     */
    @Test
    public void testGetDebitsNotFull() {
        String actual = Ledger.getDebits(6, DATES, DESCRIPTIONS, AMOUNTS);
        String expected = "03/10/2025 Rent                  -1200  -1200\n" +
                          "03/15/2025 Car payment            -425  -1625\n" +
                          "03/20/2025 Groceries              -150  -1775\n";

        assertEquals(expected, actual, 
                     "Ledger.getDebits when arrays not full");
    }

    /**
     * Tests getting debit entries when there are no debit entries in the ledger.
     */
    @Test
    public void testGetDebitsNoDebitEntries() {
        String actual = Ledger.getDebits(2, DATES, DESCRIPTIONS, AMOUNTS);
        String expected = "";

        assertEquals(expected, actual, 
                     "Ledger.getDebits when only credits have been added");
    }

    /**
     * Tests getting debit entries when the ledger is full and includes debits.
     */
    @Test
    public void testGetDebitsFullLedger() {
        String actual = Ledger.getDebits(6, DATES, DESCRIPTIONS, AMOUNTS);
        String expected = "03/10/2025 Rent                  -1200  -1200\n" +
                      "03/15/2025 Car payment            -425  -1625\n" +
                      "03/20/2025 Groceries              -150  -1775\n";

        assertEquals(expected, actual, "Ledger.getDebits when arrays are full and include debits");
    }

    /**
     * Tests getting credit entries when the ledger is not full.
     */
    @Test
    public void testGetCreditsNotFull() {
        String actual = Ledger.getCredits(6, DATES, DESCRIPTIONS, AMOUNTS);
        String expected = "03/01/2025 Checking balance       3100   3100\n" +
                          "03/15/2025 Paycheck                720   3820\n" +
                          "03/24/2025 Birthday gift           100   3920\n";

        assertEquals(expected, actual, 
                     "Ledger.getCredits when arrays not full");
    }

    /**
     * Tests getting credit entries when no entries have been added to the ledger.
     */
    @Test
    public void testGetCreditsEmptyLedger() {
        String[] emptyDates = {null, null, null};
        String[] emptyDescriptions = {null, null, null};
        int[] emptyAmounts = {0, 0, 0};

        String actual = Ledger.getCredits(0, emptyDates, emptyDescriptions, emptyAmounts);
        String expected = "";

        assertEquals(expected, actual, "Ledger.getCredits when no entries have been added");
    }

    /**
     * This section tests all the error cases for the Ledger methods. It checks if the program
     * throws the correct exceptions when given invalid inputs, like negative numbers, null values,
     * or zero amounts.
     */
    @Test
    public void testInvalidMethods() {

            // This part checks if the program throws the right errors when something goes wrong.
        // For example, if someone tries to add a null date or a zero amount, the program should
        // stop and say, "Hey, that's not allowed!"

        // A bunch of test cases are here to make sure the program handles errors correctly.
        // Each test case checks a specific error condition and makes sure the program responds
        // with the right error message.


        String[] badDates = {"03/01/2025", "03/15/2025", null, null, null};
        String[] badDescriptions = {null, null, null};
        int[] badAmounts = {3100, 0, 0}; 

        String date = "01/01/2025";
        String description = "Phone bill";
        int amount = 45;

        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(-1, DATES, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getLedger(-1, DATES, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Negative number of entries", exception.getMessage(),
                  "Testing Ledger.getLedger() - Negative number of entries exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(-1, DATES, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getCredits(-1, DATES, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Negative number of entries", exception.getMessage(),
                  "Testing Ledger.getCredits() - Negative number of entries exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(-1, DATES, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getDebits(-1, DATES, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Negative number of entries", exception.getMessage(),
                  "Testing Ledger.getDebits() - Negative number of entries exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(-5, DATES, DESCRIPTIONS, AMOUNTS, date, description, amount), 
                  "Ledger.addEntry(-5, DATES, DESCRIPTIONS, AMOUNTS, date, description, amount)");
        assertEquals("Negative number of entries", exception.getMessage(),
                  "Testing Ledger.addEntry() - Negative number of entries exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(6, null, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getLedger(6, null, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Null dates", exception.getMessage(),
                  "Testing Ledger.getLedger() - Null dates exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(6, null, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getCredits(6, null, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Null dates", exception.getMessage(),
                  "Testing Ledger.getCredits() - Null dates exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(6, null, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getDebits(6, null, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Null dates", exception.getMessage(),
                  "Testing Ledger.getDebits() - Null dates exception message"); 

        /* test null dates and that it is tested before cannot add date */
        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(6, null, DESCRIPTIONS, AMOUNTS, date, description, amount), 
                  "Ledger.addEntry(6, null, DESCRIPTIONS, AMOUNTS, date, description, amount)");
        assertEquals("Null dates", exception.getMessage(),
                  "Testing Ledger.addEntry() - Null dates exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(6, DATES, null, AMOUNTS), 
                  "Ledger.getLedger(6, DATES, null, AMOUNTS)");
        assertEquals("Null descriptions", exception.getMessage(),
                  "Testing Ledger.getLedger() - Null descriptions exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(6, DATES, null, AMOUNTS), 
                  "Ledger.getCredits(6, DATES, null, AMOUNTS)");
        assertEquals("Null descriptions", exception.getMessage(),
                  "Testing Ledger.getCredits() - Null descriptions exception message");

        /* tests null descriptions and that it is tested before null amounts */
        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(6, DATES, null, null), 
                  "Ledger.getDebits(6, DATES, null, null)");
        assertEquals("Null descriptions", exception.getMessage(),
                  "Testing Ledger.getDebits() - Null descriptions exception message"); 
        
        /* tests null descriptions and that it is tested before null date */
        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(2, DATES, null, AMOUNTS, null, description, amount), 
                  "Ledger.addEntry(2, DATES, null, AMOUNTS, date, description, amount)");
        assertEquals("Null descriptions", exception.getMessage(),
                  "Testing Ledger.addEntry() - Null descriptions exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(6, DATES, DESCRIPTIONS, null), 
                  "Ledger.getLedger(6, DATES, DESCRIPTIONS, null)");
        assertEquals("Null amounts", exception.getMessage(),
                  "Testing Ledger.getLedger() - Null amounts exception message");
                  
        /* tests null amounts and that it is tested before null entries */
        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(6, badDates, DESCRIPTIONS, null), 
                  "Ledger.getCredits(6, badDates, DESCRIPTIONS, null)");
        assertEquals("Null amounts", exception.getMessage(),
                  "Testing Ledger.getCredits() - Null amounts exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(6, DATES, DESCRIPTIONS, null), 
                  "Ledger.getDebits(6, DATES, DESCRIPTIONS, null)");
        assertEquals("Null amounts", exception.getMessage(),
                  "Testing Ledger.getDebits() - Null amounts exception message"); 

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(2, DATES, DESCRIPTIONS, null, date, description, amount), 
                  "Ledger.addEntry(2, DATES, DESCRIPTIONS, null, date, description, amount)");
        assertEquals("Null amounts", exception.getMessage(),
                  "Testing Ledger.addEntry() - Null amounts exception message");
        
        /* tests null dates entry and that it is tested before null description entries 
           or zero amount entries */
        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(6, badDates, badDescriptions, badAmounts), 
                  "Ledger.getLedger(6, badDates, badDescriptions, badDescriptions)");
        assertEquals("Too few dates", exception.getMessage(),
                  "Testing Ledger.getLedger() - Too few dates exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(6, badDates, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getCredits(6, badDates, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Too few dates", exception.getMessage(),
                  "Testing Ledger.getCredits() - Too few dates exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(6, badDates, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getDebits(6, badDates, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Too few dates", exception.getMessage(),
                  "Testing Ledger.getDebits() - Too few dates exception message"); 

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(5, badDates, DESCRIPTIONS, AMOUNTS, date, description, amount), 
                  "Ledger.addEntry(5, badDates, DESCRIPTIONS, AMOUNTS, date, description, amount)");
        assertEquals("No room for date", exception.getMessage(),
                  "Testing Ledger.addEntry() - No room for date exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(6, DATES, badDescriptions, AMOUNTS), 
                  "Ledger.getLedger(6, DATES, badDescriptions, AMOUNTS)");
        assertEquals("Too few descriptions", exception.getMessage(),
                  "Testing Ledger.getLedger() - Too few descriptions exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(6, DATES, badDescriptions, AMOUNTS), 
                  "Ledger.getCredits(6, DATES, badDescriptions, AMOUNTS)");
        assertEquals("Too few descriptions", exception.getMessage(),
                  "Testing Ledger.getCredits() - Too few descriptions exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(6, DATES, badDescriptions, AMOUNTS), 
                  "Ledger.getDebits(6, DATES, badDescriptions, AMOUNTS)");
        assertEquals("Too few descriptions", exception.getMessage(),
                  "Testing Ledger.getDebits() - Too few descriptions exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(3, DATES, badDescriptions, AMOUNTS, date, description, amount),
                 "Ledger.addEntry(3, DATES, badDescriptions, AMOUNTS, date, description, amount)");
        assertEquals("No room for description", exception.getMessage(),
                 "Testing Ledger.addEntry() - No room for description exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(6, DATES, DESCRIPTIONS, badAmounts), 
                  "Ledger.getLedger(6, DATES, DESCRIPTIONS, badAmounts)");
        assertEquals("Too few amounts", exception.getMessage(),
                  "Testing Ledger.getLedger() - Too few amounts exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(6, DATES, DESCRIPTIONS, badAmounts), 
                  "Ledger.getCredits(6, DATES, DESCRIPTIONS, badAmounts)");
        assertEquals("Too few amounts", exception.getMessage(),
                  "Testing Ledger.getCredits() - Too few amounts exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(6, DATES, DESCRIPTIONS, badAmounts), 
                  "Ledger.getDebits(6, DATES, DESCRIPTIONS, badAmounts)");
        assertEquals("Too few amounts", exception.getMessage(),
                  "Testing Ledger.getDebits() - Too few amounts exception message"); 
        
        /* tests zero amounts entry and that it is tested before cannot add  
           zero amount */
        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(3, DATES, DESCRIPTIONS, badAmounts, date, description, 0),
                 "Ledger.addEntry(3, DATES, DESCRIPTIONS, badAmounts, date, description, 0)");
        assertEquals("No room for amount", exception.getMessage(),
                 "Testing Ledger.addEntry() - No room for amount exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(5, badDates, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getLedger(5, badDates, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Null date", exception.getMessage(),
                  "Testing Ledger.getLedger() - Null date  exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(5, badDates, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getCredits(5, badDates, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Null date", exception.getMessage(),
                  "Testing Ledger.getCredits() - Null date exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(5, badDates, DESCRIPTIONS, AMOUNTS), 
                  "Ledger.getDebits(5, badDates, DESCRIPTIONS, AMOUNTS)");
        assertEquals("Null date", exception.getMessage(),
                  "Testing Ledger.getDebits() - Null date exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(4, badDates, DESCRIPTIONS, AMOUNTS, date, description, amount),
                 "Ledger.addEntry(4, badDates, DESCRIPTIONS, AMOUNTS, date, description, amount)");
        assertEquals("Null date", exception.getMessage(),
                 "Testing Ledger.addEntry() - Null date exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(2, DATES, DESCRIPTIONS, AMOUNTS, null, description, amount),
                 "Ledger.addEntry(2, DATES, DESCRIPTIONS, AMOUNTS, null, description, amount)");
        assertEquals("Cannot add null date", exception.getMessage(),
                 "Testing Ledger.addEntry() - Cannot add null date exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(3, DATES, badDescriptions, AMOUNTS), 
                  "Ledger.getLedger(3, DATES, badDescriptions, AMOUNTS)");
        assertEquals("Null description", exception.getMessage(),
                  "Testing Ledger.getLedger() - Null description exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(3, DATES, badDescriptions, AMOUNTS), 
                  "Ledger.getCredits(3, DATES, badDescriptions, AMOUNTS)");
        assertEquals("Null description", exception.getMessage(),
                  "Testing Ledger.getCredits() - Null description exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(3, DATES, badDescriptions, AMOUNTS), 
                  "Ledger.getDebits(3, DATES, badDescriptions, AMOUNTS)");
        assertEquals("Null description", exception.getMessage(),
                  "Testing Ledger.getDebits() - Null description exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(2, DATES, badDescriptions, AMOUNTS, date, description, amount),
                 "Ledger.addEntry(2, DATES, badDescriptions, AMOUNTS, date, description, amount)");
        assertEquals("Null description", exception.getMessage(),
                 "Testing Ledger.addEntry() - Null description exception message"); 

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(0, DATES, DESCRIPTIONS, AMOUNTS, date, null, amount),
                  "Ledger.addEntry(0, DATES, DESCRIPTIONS, AMOUNTS, date, null, amount)");
        assertEquals("Cannot add null description", exception.getMessage(),
                  "Testing Ledger.addEntry() - Cannot add null description exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getLedger(2, DATES, DESCRIPTIONS, badAmounts),
                  "Ledger.getLedger(2, DATES, DESCRIPTIONS, badAmounts)");
        assertEquals("Zero amount", exception.getMessage(),
                  "Testing Ledger.getLedger() - Zero amount exception message");
                 
        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getCredits(2, DATES, DESCRIPTIONS, badAmounts), 
                  "Ledger.getCredits(2, DATES, DESCRIPTIONS, badAmounts)");
        assertEquals("Zero amount", exception.getMessage(),
                  "Testing Ledger.getCredits() - Zero amount exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.getDebits(2, DATES, DESCRIPTIONS, badAmounts), 
                  "Ledger.getDebits(2, DATES, DESCRIPTIONS, badAmounts)");
        assertEquals("Zero amount", exception.getMessage(),
                  "Testing Ledger.getDebits() - Zero amount exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(2, DATES, DESCRIPTIONS, badAmounts, date, description, amount),
                 "Ledger.addEntry(2, DATES, DESCRIPTIONS, badAmounts, date, description, amount)");
        assertEquals("Zero amount", exception.getMessage(),
                 "Testing Ledger.addEntry() - Zero amount exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Ledger.addEntry(1, DATES, DESCRIPTIONS, AMOUNTS, date, description, 0), 
                  "Ledger.addEntry(1, DATES, DESCRIPTIONS, AMOUNTS, date, description, 0)");
        assertEquals("Cannot add zero amount", exception.getMessage(),
                  "Testing Ledger.addEntry() - Cannot add zero amount exception message");
 
    }
}