import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        Collections.sort(list);

        int[] result = new int[n];
        int left = 0;
        int right = n - 1;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                result[left] = list.get(i);
                left++;
            } else {
                result[right] = list.get(i);
                right--;
            }
        }

        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
