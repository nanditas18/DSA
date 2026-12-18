import java.util.*;

class Solution_27 {
    static int[] moveZerosToEnd(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                ans.add(arr[i]);
            }
        }
        int m = ans.size();
        for (int i = 0; i < n - m; i++) {
            ans.add(0);
        }
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = ans.get(i);
        }
        return result;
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
        int[] result = moveZerosToEnd(arr);
        System.out.println("Array after moving zeros to the end: " + Arrays.toString(result));
        sc.close();
    }
}