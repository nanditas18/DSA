import java.util.Arrays;

public class Array_05 {
    static void negativesOnOneSide(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (arr[i] < 0) {
                int temp = arr[i];
                for (int j = i; j > 0; j--) {
                    arr[j] = arr[j - 1];
                }
                arr[0] = temp;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = { 2, 1, -1, 0, -2, 3, -3, 4, -4, 5 };
        System.out.println("Original array: " + Arrays.toString(arr));
        negativesOnOneSide(arr);
        System.out.println("Array with negatives on one side: " + Arrays.toString(arr));
    }
}
