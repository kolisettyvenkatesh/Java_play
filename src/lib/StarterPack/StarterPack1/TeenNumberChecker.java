package lib.StarterPack.StarterPack1;

public class TeenNumberChecker {
    public static void main(String[] args) {
        System.out.println(hasTeen(1, 19, 1));
    }

    public static boolean hasTeen(int first, int second, int third) {
        return ((first >= 13 && first <= 19) || (second >= 13 && second <= 19) || (third >= 13 && third <= 19));
    }

    public static boolean isTeen(int i1)
    {
        return (i1>=13 && i1<=19);
    }
}