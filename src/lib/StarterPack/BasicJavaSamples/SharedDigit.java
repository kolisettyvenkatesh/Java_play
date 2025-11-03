package lib.StarterPack.BasicJavaSamples;

public class SharedDigit {
    public static void main(String[] args) {
        System.out.println(hasSharedDigit(11, 22));
    }

    public static boolean hasSharedDigit(int number1, int number2) {
        if (number1 >= 10 && number1 <= 99 && number2 >= 10 && number2 <= 99) {
            int firstdigitnumber1 = number1 / 10;
            int lastdigitnumber1 = number1 % 10;

            int firstdigitnumber2 = number2 / 10;
            int lastdigitnumber2 = number2 % 10;
            if ((firstdigitnumber1 == firstdigitnumber2) || (firstdigitnumber1 == lastdigitnumber2) || (lastdigitnumber1 == firstdigitnumber2) || (lastdigitnumber1 == lastdigitnumber2)) {
                return true;
            }
        }
        return false;
    }
}
