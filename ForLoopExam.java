
package vuexams.forloopexam;

import java.util.Scanner;


public class ForLoopExam {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter principal amount: ");
            double principal = input.nextDouble();
            
            System.out.print("Enter time in years: ");
            int years = input.nextInt();
            
            double rate = 0.05;  // 5% interest rate
            
            double amount = principal;
            for (int i = 1; i <= years; i++) {
                amount += amount * rate;
            }
            System.out.println("Value after " + years + " years = " + amount);
        }
      
    }
}



    
       
  