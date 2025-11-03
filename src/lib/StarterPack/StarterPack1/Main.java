package lib.StarterPack.StarterPack1;

public class Main {
    public static void main(String[] args) {
        printConversion(0);
    }

    public static long toMilesPerHour(double kilometersPerHour) {
        long milesPerHour;

        if (kilometersPerHour < 0) return -1;
        else {
            milesPerHour = Math.round(kilometersPerHour * 0.6213);
            return milesPerHour;
        }
    }

    public static void printConversion(double kilometersPerHour) {

        if (kilometersPerHour > 0) {
            long milesPerHour = toMilesPerHour(kilometersPerHour);

            System.out.println(kilometersPerHour + "km/h  =" + milesPerHour + "mi/h");
        } else {

            System.out.println("Invalid Value");
        }
    }

}