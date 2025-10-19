
package vuexams.whileloop;

import java.util.Scanner;

public class WhileLoop {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter principal amount: ");
            double principal = input.nextDouble();
            
            System.out.print("Enter time in years: ");
            int years = input.nextInt();
            
            double rate = 0.05;
            double amount = principal;
            int counter = 1;
            
            while (counter <= years) {
                amount += amount * rate;
                counter++;
            }
            
            System.out.println("Value after " + years + " years = " + amount);
        }
      
    }
}
