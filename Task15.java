import java.util.*;

// Two closest points
public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        ArrayList<Integer> sorted = new ArrayList<>(list);
        Collections.sort(sorted);

        // closest points are neighbours after sorting
        long min = Long.MAX_VALUE;
        int a = 0;
        int b = 0;
        for (int i = 1; i < n; i++) {
            long distance = (long) sorted.get(i) - sorted.get(i - 1);
            if (distance < min) {
                min = distance;
                a = sorted.get(i - 1);
                b = sorted.get(i);
            }
        }

        // original positions (starting from 1)
        int first = list.indexOf(a) + 1;
        int second = list.indexOf(b) + 1;
        System.out.println(min);
        System.out.println(Math.min(first, second) + " " + Math.max(first, second));
    }
}
