package lib.StarterPack.Switches;

public class SumOddRange {
    public static void main(String[] args) {
        System.out.println(sumOdd(100, 1000));
    }

    public static boolean isOdd(int number) {
        if (number < 0) {
            return false;
        } else if (!(number % 2 == 0)) {
            return true;
        } else
            return false;
    }

    public static int sumOdd(int start, int end) {
        int sum = 0;
        if (start <= end && (start >= 0 && end >= 0)) {
            for (int i = start; i <= end; i++) {
//                System.out.println(i);
                if (isOdd(i)) {
//                    System.out.println(i);
                    sum = sum + i;
                }
            }
            return sum;
        }
        return -1;
    }
}
