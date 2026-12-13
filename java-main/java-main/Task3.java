import java.util.ArrayList;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<Integer> first = new ArrayList<>();
        ArrayList<Integer> second = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            first.add(sc.nextInt());
        }
        for (int i = 0; i < m; i++) {
            second.add(sc.nextInt());
        }

        first.addAll(second);

        for (int x : first) {
            System.out.print(x + " ");
        }
    }
}
