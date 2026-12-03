import java.util.Scanner;

public class StudentMarksManager {

    // Method to validate marks
    public static int getValidMarks(Scanner sc, int subject) {

        int marks;

        while (true) {

            System.out.print("Enter marks for Subject " + subject + " (0-100): ");

            if (sc.hasNextInt()) {

                marks = sc.nextInt();

                if (marks >= 0 && marks <= 100) {
                    return marks;
                }

                System.out.println("Invalid marks! Enter between 0 and 100.");

            } else {

                System.out.println("Invalid input! Please enter a whole number.");
                sc.next();
            }
        }
    }

    // Method to calculate grade
    public static char calculateGrade(double average) {

        if (average >= 90) {
            return 'A';
        } else if (average >= 75) {
            return 'B';
        } else if (average >= 60) {
            return 'C';
        } else if (average >= 40) {
            return 'D';
        } else {
            return 'F';
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("      STUDENT MARKS MANAGER");
        System.out.println("================================");

        String choice;

        do {

            System.out.print("\nEnter student name: ");
            String name = sc.nextLine();

            int mark1 = getValidMarks(sc, 1);
            int mark2 = getValidMarks(sc, 2);
            int mark3 = getValidMarks(sc, 3);

            // Clear leftover newline
            sc.nextLine();

            // Calculate total and average
            int total = mark1 + mark2 + mark3;
            double average = total / 3.0;

            // Calculate grade
            char grade = calculateGrade(average);

            // Display report
            System.out.println("\n------ STUDENT REPORT ------");

            System.out.println("Student Name: " + name);
            System.out.println("Subject 1: " + mark1);
            System.out.println("Subject 2: " + mark2);
            System.out.println("Subject 3: " + mark3);

            System.out.println("Total Marks: " + total);
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Grade: " + grade);

            // Ask for another student
            System.out.print("\nDo you want to enter another student? (yes/no): ");
            choice = sc.nextLine().trim();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("\nThank you for using Student Marks Manager!");

        sc.close();
    }
}