
package vuexams.gradestudentd;

import static java.lang.System.in;
import java.util.Scanner;

public class GradeStudentD {

    public static void main(String[] args) {
       Scanner input = new Scanner(System,in);
       int count = 1;// to count students
       // Counters for each grade (1 to 9)
       int grade1 = 0, grade2 = 0, grade3 = 0, grade4 = 0, grade5 = 0;
       int grade6 = 0, grade7 - 0, grade8 = 0, grade9 = 0;
       while (count <= 5) {
           System.out.print("Enter score for student " + count + " out of 100: ");
           int score = input.nextInt();
           int grade;
           String remark;
           //Determin grade and remerk using if-else-if statements
           if (score >= 89 && score <= 100){
               grade =1;
               remark= "Distinction";
               grade1++;
           }else if (score >= 75){
               grade = 2;
               remark = "Distinction";
               grade2++;
           }else if (score >=66){
               grade = 3;
               remark = "Credit";
               grade3++;
           }else if (score >=60){
               grade = 4;
               remark = "Credit";
               grade4++;
           }else if (score >=50){
               grade = 5;
               remark = "Credit";
               grade5++;
           }else if (score >=45){
               grade = 6;
               remark = "Credit";
               grade6++;
           }else if (score >=35){
               grade = 7;
               remark = "Pass";
               grade7++;
           }else if (score >=30){
               grade = 8;
               remark = "Pass";
               grade8++;
           }else {
               grade = 9;
               remark = "Fail";
               grade9++;
           }     
               
             

               
           }
           }
       }