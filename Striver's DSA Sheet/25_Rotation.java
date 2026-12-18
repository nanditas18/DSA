import java.util.*;

class Solution_25 {
    static int[] rotate(int[] arr, String direction, int k) {
        int n = arr.length;
        k = k % n;
        if (direction.equals("left")) {
            reverse(arr, 0, k - 1);
            reverse(arr, k, n - 1);
            reverse(arr, 0, n - 1);
        } else if (direction.equals("right")) {
            reverse(arr, 0, n - k - 1);
            reverse(arr, n - k, n - 1);
            reverse(arr, 0, n - 1);
        }
        return arr;
    }

    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the direction (left/right): ");
        String direction = sc.next();
        System.out.print("Enter the number of rotations: ");
        int k = sc.nextInt();
        int[] rotatedArr = rotate(arr, direction, k);
        System.out.println("Rotated array: " + Arrays.toString(rotatedArr));
        sc.close();
    }
}