import java.util.*;

// Cyclic shift to the right by one
public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int last = list.remove(list.size() - 1);
        list.add(0, last);

        for (int x : list) {
            System.out.print(x + " ");
        }
    }
}
