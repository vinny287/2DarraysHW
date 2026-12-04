import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] scores = new int[6];

        System.out.println("Enter 6 scores (0-100):");
        for (int i = 0; i < scores.length; i++) {
            scores[i] = in.nextInt();
        }

        int passed = 0;
        for (int s : scores) {
            if (s >= 60) {          // ровно 60 считается сданным
                passed++;
            }
        }

        System.out.println("Passed: " + passed);
    }
}
