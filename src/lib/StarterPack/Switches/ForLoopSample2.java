package lib.StarterPack.Switches;

public class ForLoopSample2 {
    public static void main(String[] args) {

        int sum = 0;
        int count = 0;
        for (int i = 1; count < 5 && i < 1000; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("Values are: " + i);
                sum = sum + i;
                count++;
            }
        }
        System.out.println("Sum of all the numbers: " + sum);


    }
}
