import java.util.Arrays;

public class Task18 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6};
        int[] b = {1, 8, 3, 9, 5, 0};

        int matches = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == b[i]) {     // сравниваем элементы с одним и тем же индексом
                matches++;
            }
        }

        System.out.println("A: " + Arrays.toString(a));
        System.out.println("B: " + Arrays.toString(b));
        System.out.println("Matches: " + matches);
    }
}
