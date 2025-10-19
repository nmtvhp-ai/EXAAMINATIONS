
package vuexams.studentgrade;

import java.util.Scanner;


public class StudentGrade {

    public static void main(String[] args) {
Scanner input = new Scanner(System.in);

        // Prompt user to enter score
        System.out.print("Enter student's score out of 100: ");
        int score = input.nextInt();

        // We will continue grading in the next parts
        System.out.println("You entered: " + score);
    }
}
