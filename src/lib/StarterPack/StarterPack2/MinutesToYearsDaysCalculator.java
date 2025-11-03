package lib.StarterPack.StarterPack2;

public class MinutesToYearsDaysCalculator {
    public static void main(String[] args) {
        printYearsAndDays(530000);
    }

    public static void printYearsAndDays(long minutes) {
        if (minutes < 0) {
            System.out.println("Invalid Value");
        } else {
            long hours = minutes / 60;
            long Days = hours / 24;
            long years = Days / 365;
            System.out.println(minutes + " min = " + years + " y and " + Days % 365 + " d");
        }
    }
}