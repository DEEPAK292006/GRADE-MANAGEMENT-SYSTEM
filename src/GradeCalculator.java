import java.util.List;
import java.util.Map;

/**
 * A utility class providing advanced calculation methods for student grades.
 * This can be used in conjunction with the Student Management System.
 */
public class GradeCalculator {

    /**
     * Converts a numerical score (0-100) to a standard 4.0 GPA scale.
     */
    public static double convertToGPAPoint(double score) {
        if (score >= 90) return 4.0;
        if (score >= 80) return 3.0;
        if (score >= 70) return 2.0;
        if (score >= 60) return 1.0;
        return 0.0;
    }

    /**
     * Calculates a weighted average based on a map of scores and their respective weights.
     * @param grades Map of course names to scores
     * @param weights Map of course names to weights (e.g., 0.3 for 30%)
     * @return The weighted average score
     */
    public static double calculateWeightedAverage(Map<String, Double> grades, Map<String, Double> weights) {
        double totalWeightedScore = 0;
        double totalWeight = 0;

        for (String course : grades.keySet()) {
            if (weights.containsKey(course)) {
                double weight = weights.get(course);
                totalWeightedScore += grades.get(course) * weight;
                totalWeight += weight;
            }
        }

        return totalWeight == 0 ? 0 : totalWeightedScore / totalWeight;
    }

    /**
     * Determines the statistical distribution of grades.
     */
    public static void printGradeStatistics(List<Double> scores) {
        if (scores == null || scores.isEmpty()) {
            System.out.println("No scores available for statistics.");
            return;
        }

        double min = scores.get(0);
        double max = scores.get(0);
        double sum = 0;

        for (double score : scores) {
            if (score < min) min = score;
            if (score > max) max = score;
            sum += score;
        }

        double average = sum / scores.size();

        System.out.println("--- Grade Statistics ---");
        System.out.printf("Highest Score: %.2f\n", max);
        System.out.printf("Lowest Score:  %.2f\n", min);
        System.out.printf("Average Score: %.2f\n", average);
        System.out.println("------------------------");
    }

    // Example usage for testing purposes
    public static void main(String[] args) {
        System.out.println("Grade Calculator Utility Loaded.");
        
        // Testing GPA conversion
        double myScore = 85.5;
        System.out.println("Score: " + myScore + " | GPA Point: " + convertToGPAPoint(myScore));
    }
}
