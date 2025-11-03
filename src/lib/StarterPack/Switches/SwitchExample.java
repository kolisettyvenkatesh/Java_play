package lib.StarterPack.Switches;

public class SwitchExample {

    public static void main(String[] args) {

        char a = 'X';

        switch (a) {
            case 'A':
                System.out.println("Able");
                break;
            case 'B':
                System.out.println("Baker");
                break;
            case 'C':
                System.out.println("Charlie");
                break;
            case 'D':
                System.out.println("Dog");
                break;
            case 'E':
                System.out.println("Easy");
                break;
            default:
                System.out.println("Not Found");
                break;
            case 'X':
                System.out.println("X");
                break;

        }

    }
}
