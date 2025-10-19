
package vuexams.concavemirrorinput;

import java.util.Scanner;

public class ConcaveMirrorInput {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("=== Concave Mirror Focal Length Input ===");
            
            // Step 1: Accept object distance (u) - should be negative
            System.out.print("Enter object distance (u in cm, must be negative): ");
            double u = input.nextDouble();
            
            // Step 2: Accept image distance (v) - should be positive
            System.out.print("Enter image distance (v in cm, must be positive): ");
            double v = input.nextDouble();
            
            // Step 3: Display entered values
            System.out.println("\nYou entered:");
            System.out.println("Object distance (u): " + u + " cm");
            System.out.println("Image distance (v): " + v + " cm");
        }
    }
}

 
        