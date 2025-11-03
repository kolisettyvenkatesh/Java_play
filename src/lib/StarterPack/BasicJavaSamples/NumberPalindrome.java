package lib.StarterPack.BasicJavaSamples;

public class NumberPalindrome {

    public static void main(String[] args) {
        System.out.println(isPalindrome(1101));
    }

    public static boolean isPalindrome(int number) {

        int reversedNumber = 0;
        int originalNumber = number;
        while (number != 0) {
            int remainder = number % 10;
            reversedNumber = reversedNumber * 10 + remainder;
            number = number / 10;
        }
        return reversedNumber == originalNumber;
    }
}
