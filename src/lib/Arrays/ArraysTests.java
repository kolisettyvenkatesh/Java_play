package lib.Arrays;

import java.util.Arrays;

public class ArraysTests {

    public static void main(String[] args) {

//        Random rand = new Random();
//        int[] array1 = new int[10];
//        for (int i = 0; i < array1.length; i++) {
//            array1[i] = rand.nextInt(100);
//        }
//        System.out.println("Array 1: " + lib.Arrays.toString(array1));
//    lib.Arrays.sort(array1);
//    System.out.println("After sorting Array 1: " + lib.Arrays.toString(array1));
//
int[] sortedarray = sortingOrder(new int[]{1,5,9});
        System.out.println(Arrays.toString(sortedarray));

    }


    public static int[] sortingOrder(int[] array1) {
        System.out.println(Arrays.toString(array1));
        boolean flag = true;
        int temp;

        while (flag) {
            flag = false;
            for (int j = 0; j < array1.length - 1; j++) {
                if (array1[j] < array1[j + 1]) {
                    temp = array1[j];
                    array1[j] = array1[j + 1];
                    array1[j + 1] = temp;
                    flag = true;
                    System.out.println("_____>" + Arrays.toString(array1));

                }

            }


        }
        return array1;

    }

}
