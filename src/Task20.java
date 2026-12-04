public class Task20 {
    public static void main(String[] args) {
        int[][] m = {
                {2, 8, 3, 1},
                {9, 4, 6, 5},
                {7, 0, 11, 2}
        };

        for (int i = 0; i < m.length; i++) {
            int max = m[i][0];                 // начинаем с первого элемента строки
            for (int j = 1; j < m[i].length; j++) {
                if (m[i][j] > max) {
                    max = m[i][j];
                }
            }
            System.out.print(max);
            if (i < m.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
