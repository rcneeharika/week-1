import java.util.ArrayList;
import java.util.Scanner;

class MajorityElement2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int a[] = new int[size];
        for (int i = 0; i < size; i++)
            a[i] = sc.nextInt();

        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            int count = 0;
            for (int j = 0; j < size; j++) {
                if (a[j] == a[i]) {
                    count++;
                }
            }
            if (count > size / 3 && !result.contains(a[i])) {
                result.add(a[i]);
            }
        }

        System.out.println(result);
        sc.close();
    }
}