package vuexams.studentgrade3;
import java.util.Scanner;
public class StudentGrade3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int count = 1;  // To track number of students
        while (count <= 5) {
            System.out.print("Enter score for student " + count + " out of 100: ");
            int score = input.nextInt();
            int grade;
            String remark;
            // Determine grade and remark using if-else-if statements
            if (score >= 80 && score <= 100) {
                grade = 1;
                remark = "Distinction";
            } else if (score >= 75) {
                grade = 2;
                remark = "Distinction";
            } else if (score >= 66) {
                grade = 3;
                remark = "Credit";
            } else if (score >= 60) {
                grade = 4;
                remark = "Credit";
            } else if (score >= 50) {
                grade = 5;
                remark = "Credit";
            } else if (score >= 45) {
                grade = 6;
                remark = "Credit";
            } else if (score >= 35) {
                grade = 7;
                remark = "Pass";
            } else if (score >= 30) {
                grade = 8;
                remark = "Pass";
            } else {
                grade = 9;
                remark = "Fail";
            }
            // Display results for each student
            System.out.println("\n--- Student " + count + " Results ---");
            System.out.println("Score: " + score);
            System.out.println("Grade: " + grade);
            System.out.println("Remark: " + remark);
            System.out.println("-------------------------------\n");

            // Move to the next student
            count++;
        }
    }
}
