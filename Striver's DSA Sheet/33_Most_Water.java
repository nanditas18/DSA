import java.util.*;

class Solution_33 {
    static int mostWater(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n - 1;
        int water = 0;
        while (left < right) {
            int now = (right - left) * Math.min(height[right], height[left]);
            if (now > water) {
                water = now;
            }
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] height = new int[n];
        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }
        System.out.println(mostWater(height));
    }
}