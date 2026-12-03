import java.util.Scanner;

class MaximumSubarray {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int a[] = new int[size];
        for (int i = 0; i < size; i++)
            a[i] = sc.nextInt();

        int max = a[0];

        for (int i = 0; i < size; i++) {
            int sum = 0;
            for (int j = i; j < size; j++) {
                sum += a[j];
                if (sum > max) {
                    max = sum;
                }
            }
        }

        System.out.println(max);
        sc.close();
    }
}