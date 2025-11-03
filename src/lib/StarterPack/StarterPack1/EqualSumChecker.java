package lib.StarterPack.StarterPack1;

public class EqualSumChecker {
    public static void main(String[] args) {
        System.out.println(hasEqualSum(1, -1, 0));
    }

    public static boolean hasEqualSum(int i1, int i2, int i3) {

        if (i1 + i2 == i3)
            return true;

        return false;
    }

}