import java.util.Scanner;

class MaxCircularSubarray {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int a[] = new int[size];
        for (int i = 0; i < size; i++)
            a[i] = sc.nextInt();

        int max = a[0];

        for (int i = 0; i < size; i++) {
            int sum = 0;
            for (int j = 0; j < size; j++) {
                sum += a[(i + j) % size];
                if (sum > max) {
                    max = sum;
                }
            }
        }

        System.out.println(max);
        sc.close();
    }
}