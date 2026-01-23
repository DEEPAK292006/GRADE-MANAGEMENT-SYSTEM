import java.util.*;

/**
 * A robust Grade Management System that allows for tracking students, 
 * their courses, and calculating academic performance metrics.
 */
public class GradeManagementSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeManager manager = new GradeManager();
        boolean running = true;

        System.out.println("=== Welcome to the Java Grade Management System ===");

        while (running) {
            printMenu();
            System.out.print("\nSelect an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addStudent(scanner, manager);
                    break;
                case "2":
                    addGrade(scanner, manager);
                    break;
                case "3":
                    manager.displayAllStudents();
                    break;
                case "4":
                    generateReport(scanner, manager);
                    break;
                case "5":
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add New Student");
        System.out.println("2. Record Grade for Student");
        System.out.println("3. View All Students");
        System.out.println("4. Search & Generate Student Report");
        System.out.println("5. Exit");
    }

    private static void addStudent(Scanner scanner, GradeManager manager) {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
         System.out.print("Enter marks for 5 subjects (out of 100): ");
          System.out.print("Mathematics: ");
          double math = Double.parseDouble(scanner.nextLine());
          System.out.print("PHYSICS: ");
          double physics = Double.parseDouble(scanner.nextLine());
          System.out.print("CHEMISTRY: ");
          double chemistry = Double.parseDouble(scanner.nextLine());
          System.out.print("BIOLOGY: ");
          double biology = Double.parseDouble(scanner.nextLine());
          System.out.print("COMPUTER SCIENCE: ");
          double computerScience = Double.parseDouble(scanner.nextLine());

        if (manager.registerStudent(id, name)) {
            manager.addGradeToStudent(id, "Mathematics", math);
            manager.addGradeToStudent(id, "Physics", physics);
            manager.addGradeToStudent(id, "Chemistry", chemistry);
            manager.addGradeToStudent(id, "Biology", biology);
            manager.addGradeToStudent(id, "Computer Science", computerScience);
            System.out.println("Student registered successfully.");
        } else {
            System.out.println("Error: Student ID already exists.");
        }
    }

    private static void addGrade(Scanner scanner, GradeManager manager) {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter SUBJECT Name: ");
        String course = scanner.nextLine();
        System.out.print("Enter Grade (0.0 - 100.0): ");
       
        try {
            double grade = Double.parseDouble(scanner.nextLine());
            if (manager.addGradeToStudent(id, course, grade)) {
                System.out.println("Grade recorded successfully.");
            } else {
                System.out.println("Error: Student not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid grade format. Please enter a number.");
        }
    }

    private static void generateReport(Scanner scanner, GradeManager manager) {
        System.out.print("Enter Student ID for report: ");
        String id = scanner.nextLine();
        manager.printStudentReport(id);
    }
}

/**
 * Represents a specific course and the grade achieved.
 */
class CourseGrade {
    private String courseName;
    private double score;

    public CourseGrade(String courseName, double score) {
        this.courseName = courseName;
        this.score = score;
    }

    public String getCourseName() { return courseName; }
    public double getScore() { return score; }

    public String getLetterGrade() {
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }
}

/**
 * Represents a student with a unique ID, name, and a list of grades.
 */
class Student {
    private String id;
    private String name;
    private List<CourseGrade> grades;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    
    public void addGrade(String course, double score) {
        grades.add(new CourseGrade(course, score));
    }

    public double calculateGPA() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (CourseGrade g : grades) {
            sum += g.getScore();
        }
        return sum / grades.size();
    }

    public void displayReport() {
        System.out.println("\n============================");
        System.out.println("STUDENT REPORT CARD");
        System.out.println("ID:   " + id);
        System.out.println("Name: " + name);
        System.out.println("----------------------------");
        System.out.printf("%-20s %-10s %-10s\n", "Course", "Score", "Grade");
        for (CourseGrade g : grades) {
            System.out.printf("%-20s %-10.2f %-10s\n", g.getCourseName(), g.getScore(), g.getLetterGrade());
        }
        System.out.println("----------------------------");
        System.out.printf("Average Score: %.2f\n", calculateGPA());
        System.out.println("============================\n");
    }
}

/**
 * Manages the collection of students and performs data operations.
 */
class GradeManager {
    private Map<String, Student> students;

    public GradeManager() {
        this.students = new HashMap<>();
    }

    public boolean registerStudent(String id, String name) {
        if (students.containsKey(id)) return false;
        students.put(id, new Student(id, name));
        return true;
    }

    public boolean addGradeToStudent(String id, String course, double score) {
        Student s = students.get(id);
        if (s != null) {
            s.addGrade(course, score);
            return true;
        }
        return false;
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        System.out.println("\nRegistered Students:");
        System.out.printf("%-10s %-20s\n", "ID", "Name");
        for (Student s : students.values()) {
            System.out.printf("%-10s %-20s\n", s.getId(), s.getName());
        }
    }

    public void printStudentReport(String id) {
        Student s = students.get(id);
        if (s != null) {
            s.displayReport();
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }
}