import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] a = {4, 12, 7, 20, 3, 15, 9};

        System.out.print("Limit: ");
        int limit = in.nextInt();

        for (int i = 0; i < a.length; i++) {
            if (a[i] > limit) {
                a[i] = limit;
            }
        }

        for (int x : a) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
