import java.util.*;

class Solution_05 {
    static void reverseNumber(int num) {
        int temp = num;
        int r = 0;
        int rev = 0;
        while (temp > 0) {
            r = temp % 10;
            rev = rev * 10 + r;
            temp /= 10;
        }
        System.out.println("Reverse of " + num + " is: " + rev);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        reverseNumber(num);
    }
}
