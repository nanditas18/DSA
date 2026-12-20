import java.util.*;

class Solution_35 {
    static int maxSumSubarray(int[] arr, int k) {
        int n = arr.length;
        int sum = Integer.MIN_VALUE;
        for (int i = 0; i < n - k; i++) {
            int current = 0;
            for (int j = 0; j < k; j++) {
                current += arr[i + j];
            }
            sum = Math.max(current, sum);
        }
        return sum;
    }

    public static void main(String[] args) {
        int arr[] = { 5, 2, -1, 0, 3 };
        int k = 3;
        System.out.println(maxSumSubarray(arr, k));
    }
}