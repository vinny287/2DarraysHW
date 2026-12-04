import java.util.Arrays;

public class Task17 {
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 2, 4, 6};
        int[] doubled = new int[a.length];

        for (int i = 0; i < a.length; i++) {
            doubled[i] = a[i] * 2;
        }

        System.out.println("Original: " + Arrays.toString(a));
        System.out.println("Doubled:  " + Arrays.toString(doubled));
    }
}