package lib.StarterPack.BasicJavaSamples;

public class LastDigitChecker {
    public static void main(String[] args) {
        System.out.println(hasSameLastDigit(11, 22, 31));

    }

    public static boolean hasSameLastDigit(int number1, int number2, int number3) {
        if (number1 >= 10 && number2 >= 10 && number3 >= 10 && number1 <= 1000 && number2 <= 1000 && number3 <= 1000) {
            if ((number1 % 10 == number2 % 10) || (number2 % 10 == number3 % 10) || (number3 % 10 == number1 % 10)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean isValid(int number) {
        if (number >= 10 && number <= 1000) {
            return true;
        }
        return false;
    }
}
