import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();
        for (int x : list) {
            if (x % 2 != 0) {
                odd.add(x);
            } else {
                even.add(x);
            }
        }

        Collections.sort(odd);
        Collections.sort(even, Collections.reverseOrder());
        odd.addAll(even);

        for (int x : odd) {
            System.out.print(x + " ");
        }
    }
}
