import java.util.Scanner;

public class Task13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] a = {5, 2, 8, 2, 7, 1, 9, 4};

        System.out.print("Value to search: ");
        int target = in.nextInt();

        int index = -1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                index = i;
                break;              // нужен только первый индекс
            }
        }

        if (index == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Index: " + index);
        }
    }
}