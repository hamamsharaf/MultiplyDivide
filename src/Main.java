import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            long n = scanner.nextLong();
            System.out.println(solve(n));
        }
        scanner.close();
    }
    public static int solve(long n) {
        int count2 = 0;
        int count3 = 0;
        while (n % 2 == 0) {
            n = n / 2;
            count2++;
        }
        while (n % 3 == 0) {
            n = n / 3;
            count3++;
        }
        if (n != 1) {
            return -1;
        }
        if (count2 > count3) {
            return -1;
        }
        return count3 + (count3 - count2);
    }
}