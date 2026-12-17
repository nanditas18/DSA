import java.util.*;

class Solution_06 {
    static void armstrongOrNot(int num) {
        int temp = num;
        int sum = 0;
        int r = 0;
        while (temp > 0) {
            r = temp % 10;
            sum += r * r * r;
            temp /= 10;
        }
        if (sum == num) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is not an Armstrong number.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        armstrongOrNot(num);
        sc.close();
    }
}
