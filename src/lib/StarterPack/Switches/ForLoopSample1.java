package lib.StarterPack.Switches;

public class ForLoopSample1 {

    public static void main(String[] args) {

        for (double rate = 7.5; rate <= 10; rate = rate + 0.25) {
            System.out.println("For the amount $100, Here is the total for interest rate" + rate + "=" + calculateInterest(8500, rate));

        }
    }

    public static double calculateInterest(int amount, double interestamount) {

        return amount * (interestamount / 100);
    }
}
