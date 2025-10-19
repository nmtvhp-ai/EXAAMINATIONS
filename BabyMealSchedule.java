package vuexams.babymealschedule;
public class BabyMealSchedule {
    public static void main(String[] args) {
        // Each cup is 0.5 liters
        double cupSize = 0.5;
        // Total amount of porridge and milk (liters)
        double porridge = 2.0;
        double milk = 2.0;
        // Feeding intervals (in minutes)
        int porridgeInterval = 45;
        int milkInterval = 30;
        // Compute number of feeds for each type
        int porridgeFeeds = (int)(porridge / cupSize); // 2 / 0.5 = 4 feeds
        int milkFeeds = (int)(milk / cupSize);         // 2 / 0.5 = 4 feeds
        // Total time to finish all feeds
        int totalPorridgeTime = porridgeFeeds * porridgeInterval;
        int totalMilkTime = milkFeeds * milkInterval;
        int totalTime = totalPorridgeTime + totalMilkTime;
        System.out.println("Total feeding sessions for Porridge: " + porridgeFeeds);
        System.out.println("Total feeding sessions for Milk: " + milkFeeds);
        System.out.println("Total time to finish both meals: " + totalTime + " minutes");
        // Convert to hours and minutes for clarity
        int hours = totalTime / 60;
        int minutes = totalTime % 60;
        System.out.println("That is approximately " + hours + " hours and " + minutes + " minutes.");
    }
}
