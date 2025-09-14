

import java.util.Scanner;
import java.io.PrintWriter;
import java.nio.file.*;
import java.io.FileNotFoundException;
import java.io.File;

/**
 * DataConverter is a utility program designed to convert medical lab data between two different international formats. It transforms data between 
 * US and international measurement systems, specifically converting:
 * 
 * - Dates: from mm/dd/yyyy to dd.mm.yyyy and vice versa
 * - Heights: between inches and centimeters
 * - Weights: between pounds and kilograms
 * - Temperatures: between Fahrenheit and Celsius
 * 
 * The program reads input from a CSV file with a US_ or OT_ prefix, performs the necessary conversions, and outputs a new CSV file with the converted 
 * data in the alternate format.
 * 
 * Key features:
 * - Validates input file format and contents
 * - Handles user confirmation for file overwriting
 * - Preserves original data structure while converting units
 * 
 * @author Sattva Patel
 * @version 3/28/25
 */

public class DataConverter{

    /**
     * Converts a date from US format (mm/dd/yyyy) to other format (dd.mm.yyyy).
     * 
     * @param date The date string in US format
     * @return Converted date in other format, or null if invalid
     * @throws IllegalArgumentException if date is null
     */
    public static String convertUSDateToOtherDate(String date) {
        // Check for null input to prevent null pointer exceptions
        if (date == null) {
            throw new IllegalArgumentException("Null date");
        }

        // Validate date format: must be 10 characters with '/' in correct positions
        if (date.length() != 10 || date.charAt(2) != '/' || date.charAt(5) != '/'){
            return null;
        }

        // Extract day, month, and year from the input date
        String day = "" + date.charAt(3) + date.charAt(4);     // DD
        String month = "" + date.charAt(0) + date.charAt(1);   // MM
        String year = "" + date.charAt(6) + date.charAt(7) + date.charAt(8) + date.charAt(9); // YYYY

        // Construct and return the new date format
        String convertedDate = day + "." + month + "." + year;
        return (convertedDate);
    }

    /**
     * Converts a date from other format (dd.mm.yyyy) to US format (mm/dd/yyyy).
     * 
     * @param date The date string in other format
     * @return Converted date in US format, or null if invalid
     * @throws IllegalArgumentException if date is null
     */
    public static String convertOtherDateToUSDate(String date) {
        // Check for null input to prevent null pointer exceptions
        if (date == null){
            throw new IllegalArgumentException ("Null date");
        }

        // Validate date format: must be 10 characters with '.' in correct positions
        if (date.length() != 10 || date.charAt(2) != '.' || date.charAt(5) != '.'){
            return null;
        }

        // Extract month, day, and year from the input date
        String month = "" + date.charAt(3) + date.charAt(4);
        String day = "" + date.charAt(0) + date.charAt(1);
        String year = "" + date.charAt(6) + date.charAt(7) + date.charAt(8) + date.charAt(9); 
        
        // Construct and return the new date format
        String convertedDate = month + "/" + day + "/" + year;
        return (convertedDate);
    }

    /**
     * Processes an input file and converts its data to the specified format.
     * 
     * @param convertToOtherFormat Flag to determine conversion direction
     * @param input Input scanner reading the source file
     * @param output PrintWriter for writing converted data
     * @return True if file processed successfully, false otherwise
     * @throws IllegalArgumentException if input or output is null
     */
    public static boolean processFile (boolean convertToOtherFormat, Scanner input, 
                                   PrintWriter output){
        // Validate input scanner
        if (input == null){
            throw new IllegalArgumentException ("Null input");
        }

        // Validate output writer
        if (output == null){
            throw new IllegalArgumentException ("Null output");
        }

        try{
            // Process each line of the input file
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String convertedLine;

                // Determine conversion direction
                if (convertToOtherFormat) {
                    convertedLine = convertLineToOtherFormat (line);
                } else {
                    convertedLine = convertLineToUSFormat (line);
                }

                // If any line fails conversion, stop processing
                if (convertedLine == null) {
                    return false;
                } 

                // Write converted line to output
                output.println(convertedLine);
            }
            return true;
        } catch (Exception e){
            // Catch any unexpected errors during processing
            return false;
        }
    }

    /**
     * Converts a line of data from US format to other country's format.
     * 
     * @param line Input line in US format
     * @return Converted line in other format, or null if conversion fails
     * @throws IllegalArgumentException if line is null
     */
    public static String convertLineToOtherFormat(String line){  
        // Check for null input
        if (line == null){
            throw new IllegalArgumentException ( "Null line");
        }

        // Variables to track parsed data
        int commaCount = 0;
        String lastName = "";
        String firstName = "";
        String birthdate = "";
        String heightStr = "";
        String weightStr = "";
        String tempStr = "";

        // Track current field being parsed
        String current = "";

        // Manual parsing of CSV line
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == ',') {
                if (commaCount == 0) lastName = current;
                else if (commaCount == 1) firstName = current;
                else if (commaCount == 2) birthdate = current;
                else if (commaCount == 3) heightStr = current;
                else if (commaCount == 4) weightStr = current;
                current = "";
                commaCount++;
            } else{
                current +=c;
            }
        }

        // Ensure exactly 6 fields
        if (commaCount != 5) {
            return null;
        }

        tempStr= current;

        // Convert date format
        String convertedDate = convertUSDateToOtherDate(birthdate);
        if (convertedDate == null) {
            return null;
        }

        try {
            // Prevent temperature with units (like 32.00F)
            for (int i = 0; i < tempStr.length(); i++) {
            char c = tempStr.charAt(i);
            if (Character.isLetter(c)) {
                return null;
                }
            }

            // Parse numeric values
            Double height = Double.valueOf(heightStr);  
            Double weight = Double.valueOf(weightStr);
            Double temp = Double.valueOf(tempStr);

            // Validate numeric values
            if (height < 0 || weight < 0 || temp < 32.0){ 
                return null;
            }

            // Convert units
            double heightCM = height * 2.54;
            double weightKG = weight * 0.454;
            double tempC = (temp - 32) * 5.0 / 9.0;

            // Construct final output line
            String finalOutput = lastName + "," + firstName + "," + convertedDate + "," + String.format("%.2f", heightCM) + "," + String.format("%.2f", weightKG) + "," + String.format("%.2f", tempC);
            return finalOutput;

        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Converts a line of data from other country's format to US format.
     * 
     * @param line Input line in other country's format
     * @return Converted line in US format, or null if conversion fails
     * @throws IllegalArgumentException if line is null
     */
    public static String convertLineToUSFormat(String line){
        // Check for null input
        if (line == null){
            throw new IllegalArgumentException ( "Null line");
        }

        // Variables to track parsed data
        int commaCount = 0;
        String lastName = "";
        String firstName = "";
        String birthdate = "";
        String heightStr = "";
        String weightStr = "";
        String tempStr = "";

        // Track current field being parsed
        String current = "";

        // Manual parsing of CSV line
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == ',') {
                if (commaCount == 0) lastName = current;
                else if (commaCount == 1) firstName = current;
                else if (commaCount == 2) birthdate = current;
                else if (commaCount == 3) heightStr = current;
                else if (commaCount == 4) weightStr = current;
                current = "";
                commaCount++;
            } else{
                current +=c;
            }
        }

        // Ensure exactly 6 fields
        if (commaCount != 5) {
            return null;
        }

        tempStr= current;

        // Convert date format
        String convertedDate = convertOtherDateToUSDate(birthdate);
        if (convertedDate == null) {
            return null;
        }

        try {
            // Prevent temperature with units (like 37.00C)
            for (int i = 0; i < tempStr.length(); i++) {
                char c = tempStr.charAt(i);
                if (Character.isLetter(c)) {
                    return null;
                }
            }
            
            // Parse numeric values
            Double height = Double.valueOf(heightStr);  
            Double weight = Double.valueOf(weightStr);
            Double temp = Double.valueOf(tempStr);

            // Validate numeric values
            if (height < 0 || weight < 0 || temp < 0){ 
                return null;
            }

            // Convert units
            double heightIN = height / 2.54;
            double weightLB = weight * 2.205 ;
            double tempF = (temp * 9.0 / 5.0) + 32;

            // Construct final output line
            String finalOutput = lastName + "," + firstName + "," + convertedDate + "," + String.format("%.2f", heightIN) + "," + String.format("%.2f", weightLB) + "," + String.format("%.2f", tempF);
            return finalOutput;

        } catch (Exception e) {
            return null;
        }                
    }

    /**
     * Main method to handle file conversion with user interface and error checking.
     * 
     * @param args Command line arguments (input file path)
     */
    public static void main(String[] args) {
        // Validate number of command line arguments
        if (args.length != 1) {
            System.out.println("Usage: java -cp bin DataConverter infile");
            return;
        }

        // Validate file extension
        String inputFileName = args[0];
        if (!inputFileName.endsWith(".csv")) {
            System.out.println("Invalid input file extension");
            return;
        }

        // Check file name prefix
        Path inPath = Path.of(inputFileName);
        String fileName = inPath.getFileName().toString();
        if (!fileName.startsWith("US_") && !fileName.startsWith("OT_")) {
            System.out.println("Invalid input file prefix");
            return;
        }

        // Determine output file name based on input prefix
        String outputFileName;
        if (fileName.startsWith("US_")) {
            // Manually construct new filename by replacing US_ with OT_
            outputFileName = "";
            for (int i = 3; i < fileName.length(); i++) {
                outputFileName += fileName.charAt(i);
                }
            outputFileName = "OT_" + outputFileName;
        } else {
            // Manually construct new filename by replacing OT_ with US_
            outputFileName = "";
            for (int i = 3; i < fileName.length(); i++) {
                outputFileName += fileName.charAt(i);
            }
            outputFileName = "US_" + outputFileName;
        }

        // Check if output file exists and get user confirmation
        Path outPath = Path.of(outputFileName);
        Scanner keyboard = new Scanner(System.in);
        if (Files.exists(outPath)) {
            System.out.print(outputFileName + " exists - OK to overwrite (y,n)?: ");
            String response = keyboard.nextLine();
            if (response.length() == 0 || (response.charAt(0) != 'y' && response.charAt(0) != 'Y')) {
                return;
            }
        }

        // Try to process the file
        try {
            Scanner input = new Scanner(Path.of(inputFileName));
            PrintWriter output = new PrintWriter(outputFileName);

            // Determine conversion direction
            boolean convertToOtherFormat = fileName.startsWith("US_");
            
            // Process the file
            boolean success = processFile(convertToOtherFormat, input, output);

            // Close resources
            input.close();
            output.close();

            // Check if processing was successful
            if (!success) {
                System.out.println("Invalid input file");
                // Delete the output file if it was created
                Files.deleteIfExists(outPath);
            }

        } catch (Exception e) {
            System.out.println("Cannot create output file");
        }
    }
}