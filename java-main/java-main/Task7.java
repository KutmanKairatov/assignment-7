import java.util.ArrayList;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        ArrayList<Integer> unique = new ArrayList<>();
        for (int x : list) {
            if (!unique.contains(x)) {
                unique.add(x);
            }
        }

        for (int x : unique) {
            System.out.print(x + " ");
        }
    }
}
