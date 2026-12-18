import java.util.*;

class Solution_29 {
    static int[] union(int[] arr1, int[] arr2) {
        int m = arr1.length;
        int n = arr2.length;
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            if (!ans.contains(arr1[i])) {
                ans.add(arr1[i]);
            }
        }
        for (int i = 0; i < n; i++) {
            if (!ans.contains(arr2[i])) {
                ans.add(arr2[i]);
            }
        }
        int[] result = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in first array: ");
        int m = sc.nextInt();
        int[] arr1 = new int[m];
        System.out.println("Enter the elements of first array:");
        for (int i = 0; i < m; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.print("Enter the number of elements in second array: ");
        int n = sc.nextInt();
        int[] arr2 = new int[n];
        System.out.println("Enter the elements of second array:");
        for (int i = 0; i < n; i++) {
            arr2[i] = sc.nextInt();
        }
        int[] result = union(arr1, arr2);
        System.out.println("Union of the two arrays: " + Arrays.toString(result));
        sc.close();
    }
}