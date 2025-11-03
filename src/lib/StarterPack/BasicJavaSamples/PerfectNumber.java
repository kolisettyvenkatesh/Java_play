package lib.StarterPack.BasicJavaSamples;

public class PerfectNumber {
    public static void main(String[] args) {
        System.out.println(isPerfectNumber(-1));
    }

    public static boolean isPerfectNumber(int num) {
        if (num < 1)
            return false;
        int sum = 0;
                for (int i = 1; i < num; i++) {
                    if (num % i == 0) {
                        sum += i;
                    }
                }
        if (num == sum)
            return true;
        return false;
    }
}
