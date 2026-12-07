public class Array_06 {
    static void union(int[] arr1, int[] arr2) {
        int m = arr1.length;
        int n = arr2.length;
        int[] union = new int[m + n];
        for (int i = 0; i < m; i++) {
            union[i] = arr1[i];
        }
        for (int i = 0; i < n; i++) {
            union[m + i] = arr2[i];
        }
        System.out.print("Union of two arrays: ");
        for (int i = 0; i < union.length; i++) {
            System.out.print(union[i] + " ");
        }
    }

    static void intersection(int[] arr1, int[] arr2) {
        int m = arr1.length;
        int n = arr2.length;
        System.out.print("Intersection of two arrays: ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 4, 5 };
        int[] arr2 = { 4, 5, 6, 7, 8 };
        union(arr1, arr2);
        System.out.println();
        intersection(arr1, arr2);
    }
}
