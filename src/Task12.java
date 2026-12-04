import java.util.Scanner;
public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[10];

        System.out.println("Enter 10 integers: ");
        for (int i = 0; i < a.length; i++) {
           a[i] = sc.nextInt();
        }
        int count = 0;
        for (int x : a) {
            if (x % 3 == 0) {
                count++;
            }
        }
        System.out.println("Count = " + count);
    }
}