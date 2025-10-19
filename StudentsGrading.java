package vuexams.studentsgrading;
import java.util.Scanner;
public class StudentsGrading {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Prompt user to enter score
        System.out.print("Enter student's score out of 100: ");
        int score = input.nextInt();
        int grade;
        String remark;
        // Determine grade and remark using if-else-if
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
        // Display the score, grade, and remark
        System.out.println("\n--- RESULTS ---");
        System.out.println("Score: " + score);
        System.out.println("Grade: " + grade);
        System.out.println("Remark: " + remark);
    }
}
