
package vuexams.concavemirrorc;

import java.util.Scanner;

public class ConcaveMirrorC {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("=== Concave Mirror Verification Program ===");
            
            // Step 1: Accept object and image distances
            System.out.print("Enter object distance (u in cm, must be negative): ");
            double u = input.nextDouble();
            
            System.out.print("Enter image distance (v in cm, must be positive): ");
            double v = input.nextDouble();
            
            // Step 2: Compute focal length using mirror formula
            double f = 1 / ((1 / v) + (1 / u));
            
            // Step 3: Display the focal length
            System.out.printf("\nCalculated focal length (f): %.2f cm%n", f);
            
            // Step 4: Check if focal length is acceptable
            if (f >= 21.0 && f <= 25.0) {
                System.out.println("Mirror is ACCEPTABLE (f lies between 21.0 cm and 25.0 cm).");
            } else {
                System.out.println("Mirror is NOT acceptable (f is out of range).");
            }
        }
    }
}


      