import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/**
 * Tests for the DataConverter class that handles medical data format conversions.
 * Verifies correct conversion between US and international formats for:
 * - Dates (MM/DD/YYYY ↔ DD.MM.YYYY)
 * - Measurements (inches/cm, pounds/kg)
 * - Temperature (Fahrenheit/Celsius)
 * Also tests error handling for invalid inputs.
 * @author Suzanne Balik
 * @author Michelle Glatz 
 * @author Sattva Patel
 */
public class DataConverterTest {
    /** line in US format */
    public static final String US_LINE1 = "Brown,James,04/18/1991,68,167,99.30";
 
    /** line in other format */
    public static final String OTHER_LINE1 = "Brown,James,18.04.1991,0,0,0";
 
    /** expected line in other format */
    public static final String EXP_OTHER_LINE1 = "Brown,James,18.04.1991,172.72,75.82,37.39";
   
     /** expected line in US format */
    public static final String EXP_US_LINE1 = "Brown,James,04/18/1991,0.00,0.00,32.00";
    
    /** date in US format */
    public static final String US_DATE1 = "03/26/2029";   

    /** date in other format */
    public static final String OTHER_DATE1 = "26.03.2029"; 

    /** invalid US date format - invalid separators */
    public static final String US_DATE_BAD = "03-26-2029";   

    /** invalid other date format - no spearators */
    public static final String OTHER_DATE_BAD = "26032029"; 
    
    /** invalid US date format - incorrect number of digits */
    public static final String US_DATE_BAD2 = "03/26/999";   

    /** invalid other date format - incorrect number of digits */
    public static final String OTHER_DATE_BAD2 = "26.3.2029"; 
    

    /** invalid US input - not enough tokens on line */
    public static final String US_TOO_FEW = "O'Donnell,Betty Jo,12/28/1981,0.00,0.00\n";
    
    /** invalid US input - too many tokens on line */
    public static final String US_TOO_MANY = "O'Donnell,Betty Jo,12/28/1981,0.00,0.00,32.00,0.0\n";
           
    /** invalid US input - invalid height */
    public static final String US_INVALID_HEIGHT = 
                               "O'Donnell,Betty Jo,12/28/1981,height,0.00,32.00\n";
          
    /** invalid US input - invalid weight */
    public static final String US_INVALID_WEIGHT = "O'Donnell,Betty Jo,12/28/1981,0.00,-1,32.00\n";
          
    /** invalid US input - invalid temperature */
    public static final String US_INVALID_TEMP = "O'Donnell,Betty Jo,12/28/1981,0.00,0.00,20.00\n";

    /** invalid Other input - not enough tokens on line */
    public static final String OTHER_TOO_FEW = "O'Donnell,Betty Jo,28.12.1981,0.00,0.00\n";
    
    /** invalid Other input - too many tokens on line */
    public static final String OTHER_TOO_MANY = 
                               "O'Donnell,Betty Jo,28.12.1981,0.00,0.00,0.00,0.0\n";
           
    /** invalid Other input - invalid height */
    public static final String OTHER_INVALID_HEIGHT = 
                               "O'Donnell,Betty Jo,28.12.1981,height,0.00,0.00\n";
          
    /** invalid Other input - invalid weight */
    public static final String OTHER_INVALID_WEIGHT = 
                               "O'Donnell,Betty Jo,28.12.1981,0.00,-1,0.00\n";
          
    /** invalid input - invalid temperature */
    public static final String OTHER_INVALID_TEMP = "O'Donnell,Betty Jo,28.12.1981,0.00,0.00,0C\n";
   
    
    
    /**
     * Tests conversion of a standard US date to other format.
     * Verifies that a valid US-formatted date is correctly converted.
     */
    @Test
    public void testConvertUSDateToOtherDate1() {
        String description = "Convert Date to Other 1";
        String actual = DataConverter.convertUSDateToOtherDate(US_DATE1);
        assertEquals(OTHER_DATE1, actual, description);
    }
    
    /**
     * Tests conversion of a standard other format date to US format.
     * Verifies that a valid other-formatted date is correctly converted.
     */
    @Test
    public void testConvertOtherDateToUSDate1() {
        String description = "Convert Date to US 1";
        String actual = DataConverter.convertOtherDateToUSDate(OTHER_DATE1);
        assertEquals(US_DATE1, actual, description);
    } 


    /**
     * Tests conversion of a US date with an incorrect date (as there are not 99 months) but valid format.
     * Checks that dates with correct formatting are converted correctly.
     */
    @Test
    public void testConvertUSDateToOtherDate2() {
        String atypicalUSDate = "99/99/9999";  
        String expected = "99.99.9999";
        String actual = DataConverter.convertUSDateToOtherDate(atypicalUSDate);
        assertEquals(expected, actual, "Should convert date with any digit format");
    }

    /**
     * Tests conversion of a Other date with an incorrect date (as there are not 99 months) but valid format.
     * Checks that dates with correct formatting are converted correctly.
     */
    @Test
    public void testConvertOtherDateToUSDate2() {
        String atypicalOtherDate = "99.99.9999";  
        String expected = "99/99/9999";
        String actual = DataConverter.convertOtherDateToUSDate(atypicalOtherDate);
        assertEquals(expected, actual, "Should convert date with any digit format");
    }
    
    
    /**
    * Tests converting a US format line to the other country's format.
    * Checks if the conversion process correctly transforms date, height, weight, and temperature.
    */
    @Test
    public void testConvertLineToOther() {
        String description = "Convert Line to Other";
        String actual = DataConverter.convertLineToOtherFormat(US_LINE1);
        assertEquals(EXP_OTHER_LINE1, actual, description);
    }
    
    /**
    * Tests converting a line from the other country's format to US format.
    * Verifies accurate conversion of date, height, weight, and temperature values.
    */
    @Test
    public void testConvertLineToUS() {
        String description = "Convert Line to US";
        String actual = DataConverter.convertLineToUSFormat(OTHER_LINE1);
        assertEquals(EXP_US_LINE1, actual, description);
    } 
        

    

    
    /**
    * Tests converting a line with a complex name (multiple first/last names).
    * Checks if the method handles names with multiple words correctly.
    */
    @Test
    public void testConvertLineToOtherFormatName() {
        String complexNameLine = "De la Cruz,Mary Ellen,00/00/0000,0.00,0.00,32.00";
        String expected = "De la Cruz,Mary Ellen,00.00.0000,0.00,0.00,0.00";
        String actual = DataConverter.convertLineToOtherFormat(complexNameLine);
        assertEquals(expected, actual, "Should handle complex names with multiple words");
    }

    /**
    * Tests converting a line with a different date format.
    * Verifies date conversion for a unique date not tested elsewhere.
    */
    @Test
    public void testConvertLineToOtherFormatDate() {
        String dateLine = "Smith,John,01/31/2000,0.00,0.00,32.00";
        String expected = "Smith,John,31.01.2000,0.00,0.00,0.00";
        String actual = DataConverter.convertLineToOtherFormat(dateLine);
        assertEquals(expected, actual, "Should convert dates correctly");
    }

    /**
    * Tests converting a line with a specific height value.
    * Checks height conversion for a non-zero height.
    */
    @Test
    public void testConvertLineToOtherFormatHeight() {
        String heightLine = "Doe,Jane,00/00/0000,75.50,0.00,32.00";
        String expected = "Doe,Jane,00.00.0000,191.77,0.00,0.00";
        String actual = DataConverter.convertLineToOtherFormat(heightLine);
        assertEquals(expected, actual, "Should convert height from inches to centimeters");
    }

    /**
    * Tests converting a line with a specific weight value.
    * Checks weight conversion for a non-zero weight.
    */
    @Test
    public void testConvertLineToOtherFormatWeight() {
        String weightLine = "Johnson,Mike,00/00/0000,0.00,180.50,32.00";
        String expected = "Johnson,Mike,00.00.0000,0.00,81.95,0.00";
        String actual = DataConverter.convertLineToOtherFormat(weightLine);
        assertEquals(expected, actual, "Should convert weight from pounds to kilograms");
    }

    /**
    * Tests converting a line with a specific temperature value.
    * Checks temperature conversion for a value above 32 degrees.
    */
    @Test
    public void testConvertLineToOtherFormatTemp() {
        String tempLine = "Williams,Sarah,00/00/0000,0.00,0.00,98.60";
        String expected = "Williams,Sarah,00.00.0000,0.00,0.00,37.00";
        String actual = DataConverter.convertLineToOtherFormat(tempLine);
        assertEquals(expected, actual, "Should convert temperature from Fahrenheit to Celsius");
    }



    /**
    * Tests converting a line with a complex name (multiple first/last names).
    * Checks if the method handles names with multiple words correctly.
    */
    @Test
    public void testConvertLineToUSFormatName() {
        String complexNameLine = "De la Cruz,Mary Ellen,00.00.0000,0.00,0.00,0.00";
        String expected = "De la Cruz,Mary Ellen,00/00/0000,0.00,0.00,32.00";
        String actual = DataConverter.convertLineToUSFormat(complexNameLine);
        assertEquals(expected, actual, "Should handle complex names with multiple words");
    } 

    /**
    * Tests converting a line with a different date format.
    * Verifies date conversion for a unique date not tested elsewhere.
    */
    @Test
    public void testConvertLineToUSFormatDate() {
        String dateLine = "Smith,John,31.12.2000,0.00,0.00,0.00";
        String expected = "Smith,John,12/31/2000,0.00,0.00,32.00";
        String actual = DataConverter.convertLineToUSFormat(dateLine);
        assertEquals(expected, actual, "Should convert dates correctly");
    }

    /**
    * Tests converting a line with a specific height value.
    * Checks height conversion for a non-zero height.
    */
    @Test
    public void testConvertLineToUSFormatHeight() {
        String heightLine = "Doe,Jane,00.00.0000,191.77,0.00,0.00";
        String expected = "Doe,Jane,00/00/0000,75.50,0.00,32.00";
        String actual = DataConverter.convertLineToUSFormat(heightLine);
        assertEquals(expected, actual, "Should convert height from centimeters to inches");
    }

    /**
    * Tests converting a line with a specific weight value.
    * Checks weight conversion for a non-zero weight.
    */
    @Test
    public void testConvertLineToUSFormatWeight() {
        String weightLine = "Johnson,Mike,00.00.0000,0.00,81.87,0.00";
        String expected = "Johnson,Mike,00/00/0000,0.00,180.52,32.00";
        String actual = DataConverter.convertLineToUSFormat(weightLine);
        assertEquals(expected, actual, "Should convert weight from kilograms to pounds");
    }

    /**
    * Tests converting a line with a specific temperature value.
    * Checks temperature conversion for a value above 0 degrees.
    */
    @Test
    public void testConvertLineToUSFormatTemp() {
        String tempLine = "Williams,Sarah,00.00.0000,0.00,0.00,37.00";
        String expected = "Williams,Sarah,00/00/0000,0.00,0.00,98.60";
        String actual = DataConverter.convertLineToUSFormat(tempLine);
        assertEquals(expected, actual, "Should convert temperature from Celsius to Fahrenheit");
    }


    /**
     * Test the DataConverter methods with invalid values
     */
    @Test
    public void testInvalidMethods() {

        // Invalid test cases are provided for you below - You do NOT
        // need to add additional invalid tests. Just make sure these
        // pass!

        /* test methods with null inputs */
        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> DataConverter.convertUSDateToOtherDate(null),
                                 "DataConverter.convertUSDateToOtherDate(null)");
        assertEquals("Null date", exception.getMessage(),
                     "Testing DataConverter.convertUSDateToOtherDate(null) - " +
                     "Null date exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> DataConverter.convertOtherDateToUSDate(null),
                                 "DataConverter.convertOtherDateToUSDate(null)");
        assertEquals("Null date", exception.getMessage(),
                     "Testing DataConverter.convertOtherDateToUSDate(null) - " +
                     "Null date exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> DataConverter.processFile(true, null, null),
                                 "DataConverter.processFile(true, null, null)");
        assertEquals("Null input", exception.getMessage(),
                     "Testing DataConverter.processFile(true, null, null) - " +
                     "Null input exception message");
        
        Scanner input = new Scanner(US_LINE1);
        exception = assertThrows(IllegalArgumentException.class,
            () -> DataConverter.processFile(true, input, null),
                                 "DataConverter.processFile(true, input, null)");
        assertEquals("Null output", exception.getMessage(),
                     "Testing DataConverter.processFile(true, input, null) - " +
                     "Null output exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> DataConverter.convertLineToOtherFormat(null),
                                 "DataConverter.convertLineToOtherFormat(null)");
        assertEquals("Null line", exception.getMessage(),
                     "Testing DataConverter.convertLineToOtherFormat(null) - " +
                     "Null line exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> DataConverter.convertLineToUSFormat(null),
                                 "DataConverter.convertLineToUSFormat(null)");
        assertEquals("Null line", exception.getMessage(),
                     "Testing DataConverter.convertLineToUSFormat(null) - " +
                     "Null line exception message");
                     
        /*test methods with invalid input data */
    
        String description = 
               "ConvertUsDateToOther() with invalid date format - invalid separators";
        assertEquals(null, DataConverter.convertUSDateToOtherDate(US_DATE_BAD), description);
        description = "ConvertOtherDateToUS() with invalid date format - no separators";
        assertEquals(null, DataConverter.convertOtherDateToUSDate(OTHER_DATE_BAD), description);
        description = "ConvertUsDateToOther() with invalid date format - incorrect num of digits";
        assertEquals(null, DataConverter.convertUSDateToOtherDate(US_DATE_BAD2), description);
        description = "ConvertOtherDateToUS() with invalid date format - incorrect num of digits";
        assertEquals(null, DataConverter.convertOtherDateToUSDate(OTHER_DATE_BAD2), description);
        description = "ConvertLineToOtherFormat() with too few tokens on line";
        assertEquals(null, DataConverter.convertLineToOtherFormat(US_TOO_FEW), description);
        description = "ConvertLineToOtherFormat() with too many tokens on line";
        assertEquals(null, DataConverter.convertLineToOtherFormat(US_TOO_MANY), description);
        description = "ConvertLineToOtherFormat() with invalid height";
        assertEquals(null, DataConverter.convertLineToOtherFormat(US_INVALID_HEIGHT), description);
        description = "ConvertLineToOtherFormat() with invalid weight";
        assertEquals(null, DataConverter.convertLineToOtherFormat(US_INVALID_WEIGHT), description);
        description = "ConvertLineToOtherFormat() with invalid temperature";
        assertEquals(null, DataConverter.convertLineToOtherFormat(US_INVALID_TEMP), description);
        description = "ConvertLineToUSFormat() with too few tokens on line";
        assertEquals(null, DataConverter.convertLineToUSFormat(OTHER_TOO_FEW), description);
        description = "ConvertLineToUSFormat() with too many tokens on line";
        assertEquals(null, DataConverter.convertLineToUSFormat(OTHER_TOO_MANY), description);
        description = "ConvertLineToUSFormat() with invalid height";
        assertEquals(null, DataConverter.convertLineToUSFormat(OTHER_INVALID_HEIGHT), description);
        description = "ConvertLineToUSFormat() with invalid weight";
        assertEquals(null, DataConverter.convertLineToUSFormat(OTHER_INVALID_WEIGHT), description);
        description = "ConvertLineToUSFormat() with invalid temperature";
        assertEquals(null, DataConverter.convertLineToUSFormat(OTHER_INVALID_TEMP), description);
    } 
    
    /**
     * Tests processFile
     */
    @Test
    public void testProcessFile() throws FileNotFoundException {
        // You do NOT need to add additional processFile tests. Just make sure
        // these pass!
        
        String simulatedUSFile = "O'Donnell,Betty Jo,12/28/1981,0.00,0.00,32.00\n"; 
        String simulatedOtherFile = "O'Donnell,Betty Jo,28.12.1981,0.00,0.00,0.00\n";
        String simulatedTwoFew = "O'Donnell,Betty Jo,12/28/1981,0.00,0.00\n";
        String simulatedTooMany = "O'Donnell,Betty Jo,12/28/1981,0.00,0.00,32.00,0.0\n";
        String simulatedBadDateUS = "O'Donnell,Betty Jo,12.28.1981,0.00,0.00,32.00\n";
        String simulatedBadDateOther = "O'Donnell,Betty Jo,28/12/1981,0.00,0.00,0.00\n";        
        String simulatedBadHeight = "O'Donnell,Betty Jo,12/28/1981,height,0.00,32.00\n";
        String simulatedBadWeight = "O'Donnell,Betty Jo,12/28/1981,0.00,-1,32.00\n";
        String simulatedBadTemp = "O'Donnell,Betty Jo,12/28/1981,0.00,0.00,32.00F\n";
                                                             
     
        Scanner inputUS = new Scanner(simulatedUSFile);
        Scanner inputOther = new Scanner(simulatedOtherFile);
        
        String expectedOT = "test-files/exp_OT_test1.csv";
        String expectedUS = "test-files/exp_US_test2.csv";
        String actual = "test-files/act_file.csv"; 
        // Delete file if it already exists
        Path path = Path.of(actual);
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            // Nothing needs to be done
            e.printStackTrace();
        }
  
        PrintWriter output = new PrintWriter(new FileOutputStream(actual));
        assertTrue(DataConverter.processFile(true, inputUS, output), 
                   "test processFile with valid US input data");       
        output.close();
        assertFilesEqual(expectedOT, actual, "act_file.csv should match exp_OT_test1.csv");
 
        output = new PrintWriter(new FileOutputStream(actual));
        assertTrue(DataConverter.processFile(false, inputOther, output), 
                   "test processFile with valid Other input data");       
        output.close();
        assertFilesEqual(expectedUS, actual, "act_file.csv should match exp_US_test2.csv"); 
        
        
        /* test bad input file data, too few/many items on line, 
           invalid date, height, weight, or temp */
        Scanner input = new Scanner(simulatedTwoFew);   
        output = new PrintWriter(new FileOutputStream(actual));
        assertFalse(DataConverter.processFile(true, input, output), 
                   "test processFile with too few tokens on line");
        input = new Scanner(simulatedTooMany); 
        assertFalse(DataConverter.processFile(true, input, output), 
                   "test processFile with too many tokens on line");
        input = new Scanner(simulatedBadDateUS); 
        assertFalse(DataConverter.processFile(true, input, output), 
                   "test processFile with bad US date format");           
        input = new Scanner(simulatedBadDateOther); 
        assertFalse(DataConverter.processFile(false, input, output), 
                   "test processFile with bad Other date format"); 
        input = new Scanner(simulatedBadHeight); 
        assertFalse(DataConverter.processFile(true, input, output), 
                   "test processFile with bad height format");
        input = new Scanner(simulatedBadWeight); 
        assertFalse(DataConverter.processFile(true, input, output), 
                   "test processFile with bad weight format");
        input = new Scanner(simulatedBadTemp); 
        assertFalse(DataConverter.processFile(true, input, output), 
                   "test processFile with bad temperature format");                    
        output.close();   
                     
    }

    
    /**
     * Tests whether files contain the same contents
     * 
     * @param pathToExpected path to file with expected contents
     * @param pathToActual path to file with actual content
     * @param message message for test
     * @throws FileNotFoundException if Scanner cannot be constructed with file
     */
    private void assertFilesEqual(String pathToExpected, String pathToActual, String message)
            throws FileNotFoundException {
        try (Scanner expected = new Scanner(new FileInputStream(pathToExpected));
                Scanner actual = new Scanner(new FileInputStream(pathToActual));) {
            while (expected.hasNextLine()) {
                if (!actual.hasNextLine()) { // checks that actual has line as well
                    fail(message + ": Actual missing line(s)");
                } else { // both have another line
                    assertEquals(expected.nextLine(), actual.nextLine(),
                            message + ": Checking line equality");
                }
            }

            if (actual.hasNextLine()) {
                fail(message + ": Actual has extra line(s)");
            }
        }
    }    

}