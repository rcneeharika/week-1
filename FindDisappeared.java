import java.util.ArrayList;
import java.util.Scanner;

class FindDisappeared {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int a[] = new int[size];
        for (int i = 0; i < size; i++)
            a[i] = sc.nextInt();

        ArrayList<Integer> result = new ArrayList<>();

        for (int num = 1; num <= size; num++) {
            boolean found = false;
            for (int i = 0; i < size; i++) {
                if (a[i] == num) {
                    found = true;
                }
            }
            if (!found) {
                result.add(num);
            }
        }

        System.out.println(result);
        sc.close();
    }
}