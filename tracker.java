import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * StudentGradeManager: A console-based application to input and manage student grades,
 * calculate statistics (average, highest, lowest), and display a summary report.
 * It utilizes ArrayLists for dynamic data storage.
 */
public class StudentGradeManager {

    // --- Data Model: Nested Student Class ---

    /**
     * A simple record to hold student information.
     */
    private static class Student {
        private String name;
        private int score;

        public Student(String name, int score) {
            this.name = name;
            this.score = score;
        }

        public String getName() {
            return name;
        }

        public int getScore() {
            return score;
        }

        @Override
        public String toString() {
            return String.format("%-20s : %3d", name, score);
        }
    }

    // --- Main Logic ---

    private final List<Student> students;
    private final Scanner scanner;

    public StudentGradeManager() {
        this.students = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the grade management application.
     */
    public void run() {
        System.out.println("--- Student Grade Management System ---");

        // 1. Input Data
        inputGrades();

        if (students.isEmpty()) {
            System.out.println("\nNo student data entered. Exiting.");
            return;
        }

        // 2. Display Report
        displayReport();

        // 3. Calculate and Display Statistics
        calculateStatistics();

        System.out.println("\n--- Program finished. ---");
    }

    /**
     * Handles user input for student names and scores.
     */
    private void inputGrades() {
        System.out.println("\nEnter student names and scores (score must be 0-100).");
        System.out.println("Type 'done' for the student name to finish input.");

        while (true) {
            System.out.print("Student Name: ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("done") || name.isEmpty()) {
                break;
            }

            int score = -1;
            boolean validScore = false;
            while (!validScore) {
                System.out.print("Score for " + name + ": ");
                try {
                    String scoreInput = scanner.nextLine().trim();
                    score = Integer.parseInt(scoreInput);

                    if (score >= 0 && score <= 100) {
                        validScore = true;
                    } else {
                        System.err.println("Error: Score must be between 0 and 100.");
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Error: Invalid score format. Please enter a number.");
                }
            }

            students.add(new Student(name, score));
            System.out.println("-> Added: " + name);
        }
    }

    /**
     * Calculates and displays the average, highest, and lowest scores.
     */
    private void calculateStatistics() {
        if (students.isEmpty()) {
            return;
        }

        // Use streams for efficient calculation
        int sum = students.stream().mapToInt(Student::getScore).sum();
        double average = (double) sum / students.size();
        int highestScore = students.stream().mapToInt(Student::getScore).max().orElse(0);
        int lowestScore = students.stream().mapToInt(Student::getScore).min().orElse(0);

        // Find the names of students with the highest/lowest scores
        String highestStudents = students.stream()
                .filter(s -> s.getScore() == highestScore)
                .map(Student::getName)
                .collect(Collectors.joining(", "));

        String lowestStudents = students.stream()
                .filter(s -> s.getScore() == lowestScore)
                .map(Student::getName)
                .collect(Collectors.joining(", "));

        System.out.println("\n--- Statistical Analysis ---");
        System.out.printf("Total Students: %d\n", students.size());
        System.out.printf("Class Average:  %.2f\n", average);
        System.out.printf("Highest Score:  %d (Achieved by: %s)\n", highestScore, highestStudents);
        System.out.printf("Lowest Score:   %d (Achieved by: %s)\n", lowestScore, lowestStudents);
        System.out.println("--------------------------");
    }

    /**
     * Displays a formatted report of all students and their grades.
     */
    private void displayReport() {
        System.out.println("\n--- Student Grade Report ---");
        System.out.println("Name                 | Score");
        System.out.println("---------------------+------");

        // Sort students by score descending for a better report display
        students.stream()
                .sorted((s1, s2) -> Integer.compare(s2.getScore(), s1.getScore()))
                .forEach(System.out::println);

        System.out.println("---------------------+------");
    }

    // --- Entry Point ---

    public static void main(String[] args) {
        // We use a try-with-resources block to ensure the Scanner is closed
        try {
            new StudentGradeManager().run();
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}