import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int num = sc.nextInt();
        while (num != 0) {
            if (num > 0) {
                list.add(num);
            }
            num = sc.nextInt();
        }

        Collections.reverse(list);

        for (int x : list) {
            System.out.print(x + " ");
        }
    }
}
