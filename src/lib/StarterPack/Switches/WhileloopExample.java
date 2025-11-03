package lib.StarterPack.Switches;

public class WhileloopExample {

    public static void main(String[] args) {
        int i = 5;
        int count = 0;
        int count2 = 0;
        while ((i >= 5 && i <= 20)) {
            if (isEvenNumber(i)) {
                count++;
                if (count == 5) {
                    break;
                }
                System.out.println("Even: " + i);

            } else {
                count2++;
                System.out.println("ODD: " +i);

            }
            i++;
        }
        System.out.println(count);
        System.out.println(count2);
    }

    public static boolean isEvenNumber(int number) {

        return (number % 2 == 0);


    }


}
