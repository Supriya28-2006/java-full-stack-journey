
public class StudentAnalyzer {
    public static void main(String[] args) {

        // Student details
        String studentName = "Supriya";
        int studentAge = 20;
        int subject1 = 85;
        int subject2 = 90;
        int subject3 = 95;

        // Calculations
        int totalMarks = subject1 + subject2 + subject3;
        double averageMarks = totalMarks / 3.0;

        // Display student report
        System.out.println("===== STUDENT REPORT =====");
        System.out.println("Name: " + studentName);
        System.out.println("Age: " + studentAge);
        System.out.println("Subject 1: " + subject1);
        System.out.println("Subject 2: " + subject2);
        System.out.println("Subject 3: " + subject3);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average: " + averageMarks);

        System.out.println("===== PERFORMANCE =====");

        if (averageMarks >= 90) {
            System.out.println("Excellent Performance!");
        } else {
            System.out.println("Good Effort!");
        }
    }
}
