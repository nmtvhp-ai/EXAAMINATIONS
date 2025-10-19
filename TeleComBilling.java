package vuexams.telecombilling;
public class TeleComBilling {
    public static void main(String[] args) {
        // Initial airtime loaded by the subscriber
        double loadedAmount = 10000.0;
        // Deduct 10% service charge
        double serviceCharge = 0.10 * loadedAmount;
        double balanceAfterCharge = loadedAmount - serviceCharge;
        // Call cost rate and duration
        int callRate = 200; // UGX per second
        int callDuration = 5 * 60; // 5 minutes = 300 seconds
        // Calculate total call cost
        double callCost = callRate * callDuration;

        // Final balance after the call
        double finalBalance = balanceAfterCharge - callCost;

        // Display results
        System.out.println("Amount Loaded: UGX " + loadedAmount);
        System.out.println("Service Charge (10%): UGX " + serviceCharge);
        System.out.println("Balance After Charge: UGX " + balanceAfterCharge);
        System.out.println("Call Cost (200 UGX/sec for 5 mins): UGX " + callCost);
        System.out.println("Final Balance: UGX " + finalBalance);
    }
}
