import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int min = Collections.min(list) / 2;
        for (int i = 0; i < list.size(); i++) {
            list.set(i, list.get(i) - min);
        }

        for (int x : list) {
            System.out.print(x + " ");
        }
    }
}
