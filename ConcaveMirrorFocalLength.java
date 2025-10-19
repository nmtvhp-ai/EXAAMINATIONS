

package vuexams.concavemirrorfocallength;

import java.util.Scanner;

public class ConcaveMirrorFocalLength {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("=== Concave Mirror Focal Length Calculator ===");
            
            // Accepting object and image distances
            System.out.print("Enter object distance (u in cm, must be negative): ");
            double u = input.nextDouble();
            
            System.out.print("Enter image distance (v in cm, must be positive): ");
            double v = input.nextDouble();
            
            // Formula: 1/f = 1/v + 1/u
            double f = 1 / ((1 / v) + (1 / u));
            
            // Display result
            System.out.printf("\nCalculated focal length (f): %.2f cm%n", f);
        }
    }
}
  
        
