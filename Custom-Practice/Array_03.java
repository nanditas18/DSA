import java.util.*;

public class Array_03 {
    static void kth(int[] arr, int k) {
        if (k > arr.length) {
            System.out.println("k is greater than the length of the array");
        }
        Arrays.sort(arr);
        System.out.println(k + "th smallest element is: " + arr[k - 1]);
        System.out.println(k + "th largest element is: " + arr[arr.length - k]);
    }

    public static void main(String[] args) {
        int[] arr = { 4, 22, 1, 3, 5, 2, 6, 7, 8, 9, 49, 10, 11, 13, 14, 24, 25, 26, 27, 28, 3, 34, 35, 42, 43 };
        int k = 6;
        kth(arr, k);
    }
}
