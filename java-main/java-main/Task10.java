import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.next());
        }

        list.removeIf(word -> word.length() < 4);
        Collections.sort(list);

        for (String word : list) {
            System.out.print(word + " ");
        }
    }
}
