

public class TelecomBilling {
    public static void main(String[] args) {
        int airtimeLoaded = 10000;
        double loadingCharge = 0.10 * airtimeLoaded;
        double balance = airtimeLoaded - loadingCharge;

        int callDurationSeconds = 5 * 60; // 5 minutes in seconds
        int callRatePerSecond = 200;
        double callCost = callDurationSeconds * callRatePerSecond;

        double finalBalance = balance - callCost;
        System.out.printf("loading charge (10%%): UGX %.2f%n", loadingCharge);
        System.out.println("Balance after loading: UGX " + balance);
        System.out.println("Call cost: UGX " + callCost);
        System.out.println("Final balance: UGX " + finalBalance);
    }
    
}