import java.util.Scanner;

/**
 * A program to manage cell phone plans for students with various data options
 * and group discount capabilities.
 * 
 * @author Your Name Here
 */
public class CellPhonePlan {

    /**
     * Checks if a given date is within the valid range for the plan.
     * The valid range is between March 17, 2025, and May 15, 2025, inclusive.
     *
     * @param month The month of the date.
     * @param day The day of the date.
     * @return true if the date is within the range, false otherwise.
     */
    public static boolean isValidDate(int month, int day) {
        if (month == 3) {
            return (day >= 17 && day <= 31);
        } else if (month == 4) {
            return (day >= 1 && day <= 30);
        } else if (month == 5) {
            return (day >= 1 && day <= 15);
        } else {
            return false;
        }
    }

    /**
     * Checks if a given data plan is valid.
     * The valid plans are "10", "15", "25", "U", or "u".
     *
     * @param dataPlan The data plan to check.
     * @return true if the plan is valid, false otherwise.
     * @throws IllegalArgumentException if dataPlan is null.
     */
    public static boolean isValidPlan(String dataPlan) {
        if (dataPlan == null) {
            throw new IllegalArgumentException("Null plan");
        }
        return (dataPlan.equals("10") || dataPlan.equals("15") || dataPlan.equals("25") 
                || dataPlan.equals("U") || dataPlan.equals("u"));
    }

    /**
     * Calculates the total cost of the phone plan for 90 days.
     *
     * @param numberOfStudents The number of students in the group (1-3).
     * @param dataPlan The selected data plan.
     * @return The total cost for the 90-day plan.
     * @throws IllegalArgumentException if the number of students is out of range.
     * @throws IllegalArgumentException if dataPlan is null.
     * @throws IllegalArgumentException if the data plan is invalid.
     */
    public static int getPlanCost(int numberOfStudents, String dataPlan) {
        if (numberOfStudents < 1 || numberOfStudents > 3) {
            throw new IllegalArgumentException("Invalid number");
        }
        if (dataPlan == null) {
            throw new IllegalArgumentException("Null plan");
        }
        if (!isValidPlan(dataPlan)) {
            throw new IllegalArgumentException("Invalid plan");
        }

        int costPerMonth = 0;
        switch (dataPlan) {
            case "10":
                costPerMonth = 30;
                break;
            case "15":
                costPerMonth = 35;
                break;
            case "25":
                costPerMonth = 45;
                break;
            case "U":
            case "u":
                costPerMonth = 55;
                break;
        }

        int discount = 0;
        if (numberOfStudents == 2) {
            discount = 5;
        } else if (numberOfStudents == 3) {
            discount = 10;
        }

        int finalCostPerStudent = costPerMonth - discount;
        return finalCostPerStudent * numberOfStudents * 3;
    }

    /**
     * Determines the end date of the phone plan, which lasts for 89 days.
     *
     * @param month The starting month.
     * @param day The starting day.
     * @return A string representation of the end date in "M/D/25" format.
     * @throws IllegalArgumentException if the start date is invalid.
     */
    public static String getEndDate(int month, int day) {
        if (!isValidDate(month, day)) {
            throw new IllegalArgumentException("Invalid date");
        }

        int daysToAdd = 89;
        while (daysToAdd > 0) {
            int daysInCurrentMonth = 31;

            if (month == 4 || month == 6) {
                daysInCurrentMonth = 30;
            }

            int daysLeftInMonth = daysInCurrentMonth - day;
            if (daysToAdd > daysLeftInMonth) {
                daysToAdd -= daysLeftInMonth + 1;
                month++;
                day = 1;
            } else {
                day += daysToAdd;
                daysToAdd = 0;
            }
        }

        return month + "/" + day + "/25";
    }

    /**
     * Main method to run the cell phone plan program.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to WolfTalk!");
        System.out.println("We offer 90-day individual and group plans for up to 3 students.");
        System.out.println("Plans must start between Mar 17 and May 15, 2025.");
        System.out.println("You may choose from data plans offering 10, 15, 25, or unlimited GB per month!");
        System.out.println("When prompted, please enter the start date, whether it is a group plan, "
                + "the number of students in the group, and your data plan choice.");
        System.out.println("Your total plan cost and end date will then be output.\n");

        System.out.print("\nStart date (month day, eg. 3 17): ");
        int month = input.nextInt();
        int day = input.nextInt();

        if (isValidDate(month, day)) {
            System.out.print("Group plan (y,n): ");
            String groupResponse = input.next();
            boolean isGroupPlan = groupResponse.equalsIgnoreCase("y");

            int numStudents = 1;

            if (isGroupPlan) {
                System.out.println("Number of students: ");
                numStudents = input.nextInt();

                if (numStudents >= 2 && numStudents <= 3) {
                    System.out.print("Data plan (10,15,25,U): ");
                    String dataPlan = input.next();

                    if (isValidPlan(dataPlan)) {
                        int totalCost = getPlanCost(numStudents, dataPlan);
                        String endDate = getEndDate(month, day);
                        System.out.printf("Plan Cost: $%d.00%n", totalCost);
                        System.out.println("End Date: " + endDate);
                    } else {
                        System.out.println("Invalid plan");
                    }
                } else {
                    System.out.println("Invalid number");
                }
            } else {
                System.out.print("Data plan (10,15,25,U): ");
                String dataPlan = input.next();

                if (isValidPlan(dataPlan)) {
                    int totalCost = getPlanCost(1, dataPlan);
                    String endDate = getEndDate(month, day);
                    System.out.printf("Plan Cost: $%d.00%n", totalCost);
                    System.out.println("End Date: " + endDate);
                } else {
                    System.out.println("Invalid plan");
                }
            }
        } else {
            System.out.println("Invalid date");
        }

        input.close();
    }
}
