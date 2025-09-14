import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the CellPhonePlan program.
 * This class checks if date validation, plan validation,
 * cost calculation, and end date determination work correctly.
 * 
 * @author Suzanne Balik
 * @author Michelle Glatz
 * @author Sattva Patel
 * @version 2/5/2025
 */
public class CellPhonePlanTest {

    /**
     * Tests the earliest valid date: March 17.
     */
    @Test
    public void testIsValidDateFirstAllowedDateBoundaryValid() {
        assertTrue(CellPhonePlan.isValidDate(3, 17), "March 17 should be valid");
    }

    /**
     * Tests a date just before the earliest valid date: March 16.
     */
    @Test
    public void testIsValidDateFirstAllowedDateBoundaryInvalid() {
        assertFalse(CellPhonePlan.isValidDate(3, 16), "March 16 should be invalid");
    }

    /**
     * Tests an invalid day: April 0.
     */
    @Test
    public void testIsValidDateAprilDay0() {
        assertFalse(CellPhonePlan.isValidDate(4, 0), "April 0 should be invalid");
    }

    /**
     * Tests an invalid month: 0.
     */
    @Test
    public void testIsValidDateZeroMonth() {
        assertFalse(CellPhonePlan.isValidDate(0, 4), "Month 0 should be invalid");
    }

    /**
     * Tests the last valid day in April: April 30.
     */
    @Test
    public void testIsValidDateAprilBoundaryValid() {
        assertTrue(CellPhonePlan.isValidDate(4, 30), "April 30 should be valid");
    }

    /**
     * Tests a valid date in May: May 5.
     */
    @Test
    public void testIsValidDateMayValid() {
        assertTrue(CellPhonePlan.isValidDate(5, 5), "May 5 should be valid");
    }

    /**
     * Tests a completely invalid month: February.
     */
    @Test
    public void testIsValidDateFebruary() {
        assertFalse(CellPhonePlan.isValidDate(2, 18), "February is not within the allowed range");
    }

    /**
     * Tests an invalid plan: "4".
     */
    @Test
    public void testIsValidPlan4() {
        assertFalse(CellPhonePlan.isValidPlan("4"), "Plan '4' is not a valid option");
    }

    /**
     * Tests a valid plan: "10".
     */
    @Test
    public void testIsValidPlan10() {
        assertTrue(CellPhonePlan.isValidPlan("10"), "Plan '10' should be valid");
    }

    /**
     * Tests an invalid plan: "Unlimited".
     */
    @Test
    public void testIsValidPlanUnlimited() {
        assertFalse(CellPhonePlan.isValidPlan("Unlimited"), "'Unlimited' is not a valid plan format");
    }

    /**
     * Tests cost calculation for an individual 10GB plan.
     */
    @Test
    public void testGetPlanCostIndividual10GB() {
        assertEquals(90, CellPhonePlan.getPlanCost(1, "10"), 
                "Cost for 1 person on 10GB plan should be $90");
    }

    /**
     * Tests cost calculation for a 10GB plan with 3 students.
     */
    @Test
    public void testGetPlanCost10GBGroupOf3() {
        assertEquals(180, CellPhonePlan.getPlanCost(3, "10"), 
                "Cost for 3 people on 10GB plan should be $180");
    }

    /**
     * Tests invalid inputs by checking exceptions.
     * @throws IllegalArgumentException if invalid input is provided.
     */
    @Test
    public void testInvalidMethods() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> CellPhonePlan.getPlanCost(0, "10"),
                "Should throw exception for 0 lines");
        assertEquals("Invalid number", exception.getMessage(), 
                "Expected message for invalid line count");

        exception = assertThrows(IllegalArgumentException.class,
                () -> CellPhonePlan.getPlanCost(2, "12"),
                "Should throw exception for invalid plan");
        assertEquals("Invalid plan", exception.getMessage(), 
                "Expected message for invalid plan");

        exception = assertThrows(IllegalArgumentException.class,
                () -> CellPhonePlan.isValidPlan(null),
                "Should throw exception for null plan");
        assertEquals("Null plan", exception.getMessage(), 
                "Expected message for null plan");

        exception = assertThrows(IllegalArgumentException.class,
                () -> CellPhonePlan.getPlanCost(1, null),
                "Should throw exception for null plan");
        assertEquals("Null plan", exception.getMessage(), 
                "Expected message for null plan");
    }
}
