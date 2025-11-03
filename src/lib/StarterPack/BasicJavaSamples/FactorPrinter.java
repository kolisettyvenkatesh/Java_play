package lib.StarterPack.BasicJavaSamples;

public class FactorPrinter {
    public static void main(String[] args) {
        printFactors (32);
    }

    public static void printFactors (int number) {

        if (number < 1) {
            System.out.println("Invalid Value");
        } else {
            int counter = 1;
            while (counter <= number) {
                if (number % counter == 0) {
                    System.out.print(counter + " ");
                    counter++;
                }
                else  {
                    counter++;
                }

            }
////            for (int i = 1; i <= number; i++) {
////                if (number % i == 0) {
////                    System.out.print(i + " ");
////                }
//            }
        }
    }
}
