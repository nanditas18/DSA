import java.util.*;

class Solution_34 {
    static int[] dutchFlag(int[] arr) {
        int start = 0;
        int middle = 0;
        int end = arr.length - 1;
        while (middle <= end) {
            if (arr[middle] == 0) {
                int temp = arr[start];
                arr[start] = arr[middle];
                arr[middle] = temp;
                start++;
                middle++;
            } else if (arr[middle] == 1) {
                middle++;
            } else {
                int temp = arr[middle];
                arr[middle] = arr[end];
                arr[end] = temp;
                end--;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        dutchFlag(arr);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
