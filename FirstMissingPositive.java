import java.util.Scanner;

class FirstMissingPositive {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int a[] = new int[size];
        for (int i = 0; i < size; i++)
            a[i] = sc.nextInt();

        for (int i = 0; i < size; i++) {
            while (a[i] > 0 && a[i] <= size && a[a[i] - 1] != a[i]) {
                int correct = a[i] - 1;
                int temp = a[i];
                a[i] = a[correct];
                a[correct] = temp;
            }
        }

        int answer = size + 1;
        for (int i = 0; i < size; i++) {
            if (a[i] != i + 1) {
                answer = i + 1;
                break;
            }
        }

        System.out.println(answer);
        sc.close();
    }
}