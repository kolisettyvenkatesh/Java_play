package lib.StarterPack.BasicJavaSamples;

public class FlourPacker {
    public static void main(String[] args) {
//        System.out.println(canPack(2, 1, 5));
        System.out.println(canPack(1, 0, 4));

    }

//    public static boolean canPack(int bigCount, int smallCount, int goal) {
//        int bigCount1 = bigCount * 5;
//        int smallCount1 = smallCount;
//
//        if (bigCount1 + smallCount1 >= goal && (bigCount1 <= goal || bigCount1 >goal ) && bigCount1 >= 0 && smallCount1 >= 0) {
//            return true;
//        }
//        return false;
//    }




    private static final int BIG_WEIGHT = 5;

    public static boolean canPack(int bigCount, int smallCount, int goal) {

        if (bigCount < 0 || smallCount < 0 || goal < 0) {
            return false;
        }

        boolean result = false;
        int totalBigWeight = bigCount * BIG_WEIGHT;
        if (totalBigWeight >= goal) {
            int remaining = goal % BIG_WEIGHT;
            if (smallCount >= remaining) {
                result = true;
            }
        } else {
            if (smallCount >= goal - totalBigWeight) {
                result = true;
            }
        }
        return result;
    }



}
