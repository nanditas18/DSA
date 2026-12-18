import java.util.*;

class Solution_21 {
    static int[] largestSmallest(int[] arr) {
        int n = arr.length;
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return new int[] { max, min };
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
        int[] result = largestSmallest(arr);
        System.out.println("Largest element: " + result[0]);
        System.out.println("Smallest element: " + result[1]);
        sc.close();
    }
}
