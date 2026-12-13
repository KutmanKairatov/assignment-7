import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().trim().split("\\s+");
        ArrayList<Integer> list = new ArrayList<>();
        for (String part : parts) {
            list.add(Integer.parseInt(part));
        }

        Collections.sort(list);

        for (int x : list) {
            System.out.print(x + " ");
        }
    }
}
