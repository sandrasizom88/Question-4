public class BabyFeedingSchedule {
    public static void main(String[] args) {
        double porridge = 2.0; // liters
        double milk = 2.0;     // liters
        double porridgeFeed = 0.25; 
        double milkFeed = 0.5;      

        int time = 0; //total time
        boolean nextIsPorridge = true;

        while (porridge >= porridgeFeed || milk >= milkFeed) {
            if (nextIsPorridge && porridge >= porridgeFeed) {
                porridge -= porridgeFeed;
                time += 45;
                nextIsPorridge = false; // Next is milk
            } else if (!nextIsPorridge && milk >= milkFeed) {
                milk -= milkFeed;
                time += 30;
                nextIsPorridge = true; // Next is porridge
            } else {
                // alternate after the meals such that after porridge the baby takes milk
                if (porridge >= porridgeFeed) {
                    porridge -= porridgeFeed;
                    time += 45;
                    nextIsPorridge = false;
                } else if (milk >= milkFeed) {
                    milk -= milkFeed;
                    time += 30;
                    nextIsPorridge = true;
                } else {
                    break; 
                }
            }
        }

        System.out.println("Total time to finish both porridge and milk: " + time + " minutes.");
        int hours = time / 60;
        int minutes = time % 60;
        System.out.println("Which is " + hours + " hours and " + minutes + " minutes.");
    }
}