package lib.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MinimumElement {
    public static void main(String[] args) {
        int num = readInteger();
        int[] numberslist = readElements(num);
        System.out.println(Arrays.toString(numberslist));
        System.out.println("Minimun Number is : " + findMin(numberslist));

    }

    private static int readInteger() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the count of integers to find: ");
        int number = input.nextInt();
        return number;
    }

    private static int[] readElements(int number) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter integers one by one: ");
        int[] array = new int[number];
        for (int i = 0; i < number; i++) {
            array[i] = input.nextInt();
        }
        return array;

    }

    private static int findMin(int[] array) {
        int min = array[0];
//        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
//                index = i;
            }
        }
        return min;
    }
}


