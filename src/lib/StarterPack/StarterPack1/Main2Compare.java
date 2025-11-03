package lib.StarterPack.StarterPack1;

public class Main2Compare {
    public static void main(String[] args) {
        printConversion(10);
    }

    public static long toMilesPerHour(double kilometersPerHour) {

        if (kilometersPerHour > 0) {
            return Math.round(kilometersPerHour / 1.609);
        }

        return 0;
    }

    public static void printConversion(double kilometersPerHour) {

        if (kilometersPerHour < 0) {
            System.out.println("Invalid Value");
            return;
        }
        long milesPerHour = toMilesPerHour(kilometersPerHour);
        System.out.println(kilometersPerHour + " km/h = " + milesPerHour + " mi/h");
    }
}

