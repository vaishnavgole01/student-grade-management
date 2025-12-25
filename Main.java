import java.util.*;
import java.io.*;

class task2 {

    private static String[] studentNames;
    private static double[][] studentMarks;
    private static final int MAX_STUDENTS = 100;
    private static final int SUBJECT_COUNT = 5;
    private static int studentCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        studentNames = new String[MAX_STUDENTS];
        studentMarks = new double[MAX_STUDENTS][SUBJECT_COUNT];

        boolean running = true;

        while (running) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report File");
            System.out.println("6. Display Report");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = getValidInt(1, 7);

            switch (choice) {
                case 1: addStudentMarks(); break;
                case 2: viewAllStudents(); break;
                case 3: calculateAverages(); break;
                case 4: findTopPerformers(); break;
                case 5: generateReport(); break;
                case 6: displayReport(); break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using Grade Management System!");
                    break;
            }
        }
        scanner.close();
    }

    private static void addStudentMarks() {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Maximum student limit reached!");
            return;
        }

        System.out.print("\nEnter Student Name: ");
        String name = scanner.nextLine();
        studentNames[studentCount] = name;

        String[] subjects = {"Mathematics", "Science", "English", "History", "Computer"};

        System.out.println("Enter marks (0–100):");
        for (int i = 0; i < SUBJECT_COUNT; i++) {
            System.out.print(subjects[i] + ": ");
            studentMarks[studentCount][i] = getValidMark();
        }

        studentCount++;
        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {
        if (studentCount == 0) {
            System.out.println("No students found!");
            return;
        }

        System.out.printf("\n%-20s %-10s %-10s %-10s %-10s %-10s %-10s\n",
                "Student Name", "Math", "Science", "English", "History", "Computer", "Average");

        for (int i = 0; i < studentCount; i++) {
            double avg = calculateStudentAverage(i);
            System.out.printf("%-20s %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f\n",
                    studentNames[i],
                    studentMarks[i][0], studentMarks[i][1], studentMarks[i][2],
                    studentMarks[i][3], studentMarks[i][4],
                    avg);
        }
    }

    private static void calculateAverages() {
        if (studentCount == 0) {
            System.out.println("No students found!");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
            double avg = calculateStudentAverage(i);
            System.out.println(studentNames[i] + " :- Average: " + String.format("%.2f", avg)
                    + " | Grade: " + getGrade(avg));
        }
    }

    private static double calculateStudentAverage(int index) {
        double sum = 0;
        for (int j = 0; j < SUBJECT_COUNT; j++) {
            sum += studentMarks[index][j];
        }
        return sum / SUBJECT_COUNT;
    }

    private static void findTopPerformers() {
        if (studentCount == 0) {
            System.out.println("No students found!");
            return;
        }

        double maxAvg = calculateStudentAverage(0);

        for (int i = 1; i < studentCount; i++) {
            double avg = calculateStudentAverage(i);
            if (avg > maxAvg) maxAvg = avg;
        }

        System.out.println("\n=== TOP PERFORMER(S) ===");
        System.out.printf("Highest Average: %.2f\n", maxAvg);

        for (int i = 0; i < studentCount; i++) {
            double avg = calculateStudentAverage(i);
            if (avg == maxAvg) {
                System.out.println(studentNames[i] + " | Avg: " +
                        String.format("%.2f", avg) + " | Grade: " + getGrade(avg));
            }
        }
    }

    private static void generateReport() {
        if (studentCount == 0) {
            System.out.println("No students to generate report!");
            return;
        }

        try {
            FileWriter fw = new FileWriter("Student_Report.txt");

            fw.write("===== STUDENT GRADE REPORT =====\n\n");
            String[] subjects = {"Mathematics", "Science", "English", "History", "Computer"};

            for (int i = 0; i < studentCount; i++) {
                fw.write("Student Name: " + studentNames[i] + "\n");

                for (int j = 0; j < SUBJECT_COUNT; j++) {
                    fw.write(subjects[j] + ": " + studentMarks[i][j] + "\n");
                }

                double avg = calculateStudentAverage(i);
                fw.write("Average: " + String.format("%.2f", avg) + "\n");
                fw.write("Grade  : " + getGrade(avg) + "\n");
                fw.write("---------------------------------\n");
            }

            // Top performers
            double maxAvg = calculateStudentAverage(0);
            for (int i = 1; i < studentCount; i++) {
                double avg = calculateStudentAverage(i);
                if (avg > maxAvg) maxAvg = avg;
            }

            fw.write("\n===== TOP PERFORMER(S) =====\n");
            for (int i = 0; i < studentCount; i++) {
                double avg = calculateStudentAverage(i);
                if (avg == maxAvg) {
                    fw.write(studentNames[i] + " | Avg: " +
                            String.format("%.2f", avg) +
                            " | Grade: " + getGrade(avg) + "\n");
                }
            }

            fw.close();
            System.out.println("Report saved as Student_Report.txt");

        } catch (IOException e) {
            System.out.println("Error writing report file.");
        }
    }

    private static void displayReport() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("Student_Report.txt"));
            String line;

            System.out.println("\n===== DISPLAYING REPORT =====\n");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        } catch (IOException e) {
            System.out.println("Report not found — generate it first.");
        }
    }

    private static String getGrade(double avg) {
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "F";
    }

    private static int getValidInt(int min, int max) {
        while (true) {
            try {
                int v = Integer.parseInt(scanner.nextLine());
                if (v >= min && v <= max) return v;
            } catch (Exception ignored) {}
            System.out.print("Enter a number between " + min + " and " + max + ": ");
        }
    }

    private static double getValidMark() {
        while (true) {
            try {
                double v = Double.parseDouble(scanner.nextLine());
                if (v >= 0 && v <= 100) return v;
            } catch (Exception ignored) {}
            System.out.print("Enter valid marks (0–100): ");
        }
    }
}
