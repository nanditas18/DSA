import java.util.Scanner;

class Solution_04 {
    static void CountDigits(int num) {
        int count = 0;
        int temp = num;
        while (temp > 0) {
            temp /= 10;
            count++;
        }
        System.out.println("Number of digits in " + num + " is: " + count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        CountDigits(num);
    }
}
