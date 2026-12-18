import java.util.*;

class Solution_28 {
    static int linearSearch(int[] arr, int find) {
        int n = arr.length;
        int index = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == find) {
                index = i;
            }
        }
        return index;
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
        System.out.print("Enter the element to find: ");
        int find = sc.nextInt();
        int index = linearSearch(arr, find);
        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
        sc.close();
    }
}