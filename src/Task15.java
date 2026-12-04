public class Task15 {
    public static void main(String[] args) {
        int[] prices = {10, 20, 15, 5, 25};

        int total = 0;
        for (int p : prices) {
            total += p;
        }

        double average = (double) total / prices.length;   // без (double) было бы целочисленное деление

        System.out.println("Total: " + total + "; average: " + average);
    }
}