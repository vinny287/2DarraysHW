public class Task19 {
    public static void main(String[] args) {
        int[][] m = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int i = 0; i < m.length; i++) {
            int sum = 0;
            for (int j = 0; j < m[i].length; j++) {
                sum += m[i][j];
            }
            System.out.print(sum);
            if (i < m.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
