package lib.Arrays;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {

//        int[] array = {1, 2, 3, 4, 5};
//        System.out.println(lib.Arrays.toString(array));
//        System.out.println(lib.Arrays.toString(reverse(array)));

        reverse(new int[]{1,2,3,4,5,6});

    }

    public static void reverse(int[] a) {
        System.out.println(Arrays.toString(a));
        for (int i = 0; i < a.length / 2; i++) {
            int temp = a[i];
            a[i] = a[a.length - i - 1];
            a[a.length - i - 1] = temp;
        }
        System.out.println(Arrays.toString(a));

    }
}
