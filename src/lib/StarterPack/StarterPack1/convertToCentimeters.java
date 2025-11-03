package lib.StarterPack.StarterPack1;

public class convertToCentimeters {

    public static void main(String[] args) {
        convertToCentimeters1(5, 11);
    }

    public static void convertToCentimeters1(int heightInInches) {

        double heightINCms = (double) (2.4 * heightInInches);
        System.out.println("The height in Centimeters is: " + heightINCms);

    }

    public static void convertToCentimeters1(int heightInFeet, int remheightInInches) {

        int totalInches = ((heightInFeet * 12) + remheightInInches);
        convertToCentimeters1(totalInches);

    }
}
