package lib.StarterPack.StarterPack1;

public class SecondsAndMinutesChallenge {

    public static void main(String[] args) {
        getDurationString(-90);
    }

    public static void getDurationString(int seconds) {

        if (seconds >= 0) {
            int minutes = seconds / 60;
                System.out.println(getDurationString(minutes, seconds));
        }
        else {
            System.out.println("Seconds should be greater than 0");
        }

    }

    public static String getDurationString(int minutes, int seconds) {

        int hours = minutes / 60;
        int remainingminutes = minutes % 60;
        int remainingseconds = seconds % 60;

        return hours + "h " + remainingminutes + "m " + remainingseconds + "s";
    }

}
