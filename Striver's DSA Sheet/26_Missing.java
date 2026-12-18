import java.util.*;

class Solution_26 {
    static int findMissingNumber(int[] arr) {
        int n = arr.length + 1;
        int totalSum = n * (n + 1) / 2;
        int arrSum = 0;
        for (int num : arr) {
            arrSum += num;
        }
        return totalSum - arrSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements (n-1): ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements (from 1 to n with one missing):");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int missingNumber = findMissingNumber(arr);
        System.out.println("The missing number is: " + missingNumber);
        sc.close();
    }
}