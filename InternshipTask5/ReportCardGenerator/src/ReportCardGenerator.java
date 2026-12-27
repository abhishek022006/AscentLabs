import java.io.*;

public class ReportCardGenerator {

    // Calculate grade
    static String calculateGrade(double percentage) {

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 40) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {

        String inputFile = "D:\\Abhishek\\InternshipTask5\\ReportCardGenerator\\src\\students.txt";
        String outputFile = "report.txt";

        int totalStudents = 0;
        int invalidRecords = 0;

        try (
                BufferedReader br = new BufferedReader(
                        new FileReader(inputFile));

                PrintWriter pw = new PrintWriter(
                        new FileWriter(outputFile))
        ) {

            String line;

            pw.println("========== STUDENT REPORT CARD ==========");
            pw.println();

            pw.printf("%-20s %-12s %-12s %-10s%n",
                    "Student Name", "Marks", "Percentage", "Grade");

            pw.println("----------------------------------------------------");

            while ((line = br.readLine()) != null) {

                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {

                    String[] data = line.split(",", 2);

                    if (data.length != 2 ||
                            data[0].trim().isEmpty()) {

                        throw new IllegalArgumentException(
                                "Invalid student record");
                    }

                    String name = data[0].trim();

                    double marks = Double.parseDouble(
                            data[1].trim());

                    // Validate marks
                    if (marks < 0 || marks > 100) {
                        throw new IllegalArgumentException(
                                "Marks must be between 0 and 100");
                    }

                    // Calculate percentage
                    double percentage = marks;

                    // Calculate grade
                    String grade = calculateGrade(percentage);

                    // Write student report
                    pw.printf("%-20s %-12.2f %-12.2f %-10s%n",
                            name, marks, percentage, grade);

                    totalStudents++;

                } catch (NumberFormatException e) {

                    System.out.println(
                            "Invalid marks found: " + line);

                    invalidRecords++;

                } catch (IllegalArgumentException e) {

                    System.out.println(
                            "Invalid record: " + line +
                                    " - " + e.getMessage());

                    invalidRecords++;
                }
            }

            pw.println();
            pw.println("Total valid students: " + totalStudents);
            pw.println("Invalid records: " + invalidRecords);

            System.out.println("Report generated successfully!");
            System.out.println("Output file: " + outputFile);
            System.out.println("Total students: " + totalStudents);
            System.out.println("Invalid records: " + invalidRecords);

        } catch (FileNotFoundException e) {

            System.out.println(
                    "Error: Input file not found: " + inputFile);

        } catch (IOException e) {

            System.out.println(
                    "File handling error: " + e.getMessage());
        }
    }
}