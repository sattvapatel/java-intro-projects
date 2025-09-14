import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the LedgerDate class, verifying constructor, getters, toString,
 * equals, compareTo, and exception handling for valid and invalid dates.
 * 
 * @author Jessica Young Schmidt
 * @author Sattva Patel
 */
public class LedgerDateTest {

    /**
     * Tests the public constants MIN_YEAR and MAX_YEAR of the LedgerDate class.
     */
    @Test
    public void testPublicConstants() {
        assertEquals(2020, LedgerDate.MIN_YEAR, "Tests value of LedgerDate.MIN_YEAR");
        assertEquals(2050, LedgerDate.MAX_YEAR, "Tests value of LedgerDate.MAX_YEAR");
    }

    /**
     * Tests the constructor and getter methods for valid LedgerDate values.
     */
    @Test
    public void testConstructorAndGetters() {
        LedgerDate date = new LedgerDate(7, 19, 2024);
        assertEquals(2024, date.getYear());
        assertEquals(7, date.getMonth());
        assertEquals(19, date.getDay());
        assertEquals(20240719, date.getDate());

        date = new LedgerDate(11, 8, 2040);
        assertEquals(2040, date.getYear());
        assertEquals(11, date.getMonth());
        assertEquals(8, date.getDay());
        assertEquals(20401108, date.getDate());
    }

    /**
     * Tests the constructor and getter methods for edge cases and leap year dates.
     */
    @Test
    public void testConstructorAndGettersStudent() {
        // Edge year 2020
        LedgerDate date1 = new LedgerDate(1, 1, 2020);
        assertEquals(20200101, date1.getDate(), "Date should be 20200101");

        // Edge year 2050
        LedgerDate date2 = new LedgerDate(12, 31, 2050);
        assertEquals(20501231, date2.getDate(), "Date should be 20501231");

        // Leap year date
        LedgerDate date3 = new LedgerDate(2, 29, 2020);
        assertEquals(20200229, date3.getDate(), "Date should be 20200229");
    }

    /**
     * Tests the equals and compareTo methods for LedgerDate,
     * ensuring correct comparisons for same and different dates.
     */
    @Test
    public void testEqualsAndCompareTo() {
        LedgerDate date = new LedgerDate(2, 28, 2024);
        LedgerDate date2 = new LedgerDate(2, 28, 2024);
        assertTrue(date.equals(date));
        assertTrue(date.equals(date2));
        assertTrue(date2.equals(date));
        assertEquals(0, date.compareTo(date2));

        LedgerDate date3 = new LedgerDate(2, 28, 2025);
        assertFalse(date.equals(date3));
        assertTrue(date.compareTo(date3) < 0);

        date3 = new LedgerDate(2, 27, 2024);
        assertTrue(date.compareTo(date3) > 0);

        date3 = new LedgerDate(3, 28, 2024);
        assertTrue(date.compareTo(date3) < 0);

        assertFalse(date.equals("Hello"));
        assertFalse(date.equals(null));
    }

    /**
     * Tests the toString method for proper MM/DD/YYYY formatting of the date.
     */
    @Test
    public void testToString() {
        LedgerDate date = new LedgerDate(2, 29, 2024);
        assertEquals("02/29/2024", date.toString());

        date = new LedgerDate(6, 15, 2040);
        assertEquals("06/15/2040", date.toString());
    }

    /**
     * Additional tests for the toString method using different dates,
     * including single-digit month and day values.
     */
    @Test
    public void testToStringStudent() {
        LedgerDate date1 = new LedgerDate(1, 1, 2025);
        assertEquals("01/01/2025", date1.toString());

        LedgerDate date2 = new LedgerDate(12, 31, 2030);
        assertEquals("12/31/2030", date2.toString());

        LedgerDate date3 = new LedgerDate(9, 9, 2021);
        assertEquals("09/09/2021", date3.toString());
    }

    /**
     * Tests the constructor for various invalid inputs,
     * ensuring exceptions are thrown with the correct message.
     */
    @Test
    public void testConstructorExceptions() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(1, 2, 2000));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(1, 2, 3000));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(11, 31, 2020));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(11, -11, 2020));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(2, 29, 2021));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(2, 30, 2020));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(13, 1, 2040));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(1, 1, -2040));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(1, 0, 2040));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(0, 2, 2040));
        assertEquals("Invalid date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
                () -> new LedgerDate(-1, 2, 2040));
        assertEquals("Invalid date", exception.getMessage());
    }
}
