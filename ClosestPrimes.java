import java.util.Scanner;

class ClosestPrimes {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int left = sc.nextInt();
        int right = sc.nextInt();

        int prev = -1;
        int num1 = -1, num2 = -1;
        int minGap = Integer.MAX_VALUE;

        for (int i = left; i <= right; i++) {
            if (isPrime(i)) {
                if (prev != -1 && i - prev < minGap) {
                    minGap = i - prev;
                    num1 = prev;
                    num2 = i;
                }
                prev = i;
            }
        }

        System.out.println("[" + num1 + ", " + num2 + "]");
        sc.close();
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}