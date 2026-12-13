import java.util.*;

// Count words that start with 'A'
public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.next());
        }

        int count = 0;
        for (String word : list) {
            if (word.startsWith("A")) {
                count++;
            }
        }
        System.out.println(count);
    }
}
