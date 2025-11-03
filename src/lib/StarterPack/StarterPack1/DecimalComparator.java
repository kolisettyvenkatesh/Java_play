package lib.StarterPack.StarterPack1;

public class DecimalComparator {
    public static void main(String[] args) {
        System.out.println(areEqualByThreeDecimalPlaces(3.0, 3.0));
    }

    public static boolean areEqualByThreeDecimalPlaces(double d1, double d2) {
        System.out.println(d1*1000);
        System.out.println(d2*1000);

        int result = (int) (d1 * 1000);
        int result2 = (int) (d2 * 1000);

        System.out.println(result);
        System.out.println(result2);

        if (result == result2) {
            return true;
        }
        return false;
    }


}