import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.next());
        }

        Collections.sort(list);

        for (String word : list) {
            System.out.println(word);
        }
    }
}
