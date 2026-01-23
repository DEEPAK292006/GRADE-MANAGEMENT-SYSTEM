import java.util.List;
import java.util.Map;

/**
 * A class dedicated to generating various types of academic reports.
 * Works alongside GradeCalculator to provide formatted outputs.
 */
public class ReportGenerator {

    /**
     * Generates a formal transcript string for a student.
     */
    public static String generateTranscript(String studentName, String studentId, Map<String, Double> courseGrades) {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("         OFFICIAL TRANSCRIPT            \n");
        sb.append("========================================\n");
        sb.append(String.format("Student Name: %s\n", studentName));
        sb.append(String.format("Student ID:   %s\n", studentId));
        sb.append("----------------------------------------\n");
        sb.append(String.format("%-20s | %-7s | %-5s\n", "Course", "Score", "GPA"));
        sb.append("----------------------------------------\n");

        double totalGPAPoints = 0;
        int courseCount = 0;

        for (Map.Entry<String, Double> entry : courseGrades.entrySet()) {
            double score = entry.getValue();
            double gpaPoint = GradeCalculator.convertToGPAPoint(score);
            sb.append(String.format("%-20s | %-7.2f | %-5.1f\n", entry.getKey(), score, gpaPoint));
            
            totalGPAPoints += gpaPoint;
            courseCount++;
        }

        double cumulativeGPA = (courseCount == 0) ? 0 : totalGPAPoints / courseCount;
        
        sb.append("----------------------------------------\n");
        sb.append(String.format("Cumulative GPA: %.2f\n", cumulativeGPA));
        sb.append("Academic Standing: " + getStanding(cumulativeGPA) + "\n");
        sb.append("========================================\n");

        return sb.toString();
    }

    /**
     * Generates a summary report for a class or group of students.
     */
    public static void generateClassSummary(String className, List<Double> allAverages) {
        System.out.println("Class Summary Report: " + className);
        GradeCalculator.printGradeStatistics(allAverages);
        
        int honorsCount = 0;
        for (Double avg : allAverages) {
            if (avg >= 90) honorsCount++;
        }
        
        System.out.println("Students on Honor Roll (90+): " + honorsCount);
    }

    /**
     * Helper method to determine academic standing based on GPA.
     */
    private static String getStanding(double gpa) {
        if (gpa >= 3.5) return "First Class Honors";
        if (gpa >= 3.0) return "Second Class Upper";
        if (gpa >= 2.0) return "Satisfactory";
        return "Probation";
    }

    public static void main(String[] args) {
        // Mock data for demonstration
        Map<String, Double> sampleGrades = Map.of(
            "Advanced Java", 92.0,
            "Database Systems", 88.5,
            "Web Dev", 95.0
        );

        String transcript = generateTranscript("John Doe", "JD2024", sampleGrades);
        System.out.println(transcript);
    }
}
