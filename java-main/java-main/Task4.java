import java.util.*;

// Count and sum of negative numbers
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // decimal point is "."
        int n = sc.nextInt();
        ArrayList<Double> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextDouble());
        }

        int count = 0;
        double sum = 0;
        for (double x : list) {
            if (x < 0) {
                count++;
                sum += x;
            }
        }
        System.out.printf(Locale.US, "%d %.2f", count, sum);
    }
}
