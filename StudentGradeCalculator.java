import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("📚 Welcome to the Student Grade Calculator! 📚");
        System.out.print("Enter the number of subjects: ");
        int subjects = sc.nextInt();

        int[] marks = new int[subjects];
        int totalMarks = 0;

        
        for (int i = 0; i < subjects; i++) {
            System.out.print("👉 Enter marks obtained in Subject " + (i + 1) + " (out of 100): ");
            marks[i] = sc.nextInt();

            
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("⚠️ Please enter valid marks between 0 and 100.");
                i--; 
                continue;
            }
            totalMarks += marks[i];
        }

        double averagePercentage = (double) totalMarks / subjects;

        String grade;
        if (averagePercentage >= 90) {
            grade = "A+ (Excellent 🎉)";
        } else if (averagePercentage >= 80) {
            grade = "A (Great Job 👏)";
        } else if (averagePercentage >= 70) {
            grade = "B (Good 🙂)";
        } else if (averagePercentage >= 60) {
            grade = "C (Keep Improving 💪)";
        } else if (averagePercentage >= 50) {
            grade = "D (Needs More Effort 📘)";
        } else {
            grade = "F (Better Luck Next Time ❌)";
        }

        System.out.println("\n========== 📊 STUDENT RESULT 📊 ==========");
        System.out.println("Total Marks Obtained : " + totalMarks + " / " + (subjects * 100));
        System.out.printf("Average Percentage   : %.2f%%\n", averagePercentage);
        System.out.println("Grade                : " + grade);
        System.out.println("==========================================");
        System.out.println("✨ Thank you for using the Student Grade Calculator! ✨");

        sc.close();
    }
}
