import java.util.*;

class Solution_01 {
    static void primeOrNot(int num) {
        int flag = 0;
        for (int i = 2; i * i < num; i++) {
            if (num % i == 0) {
                flag = 1;
                break;
            }
        }
        if (flag == 0) {
            System.out.println(num + " is prime.");
        } else {
            System.out.println(num + " is not prime.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        primeOrNot(num);
    }
}
