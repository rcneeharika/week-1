import java.util.Scanner;

class BadPairs {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int a[] = new int[size];
        for (int i = 0; i < size; i++)
            a[i] = sc.nextInt();

        long count = 0;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (j - i != a[j] - a[i]) {
                    count++;
                }
            }
        }
        System.out.println(count);
        sc.close();
    }
}