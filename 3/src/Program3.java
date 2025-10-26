import java.util.Random;

public class Program3 {
    public static void main(String[] args) {
        int[][] m = new int[5][5];
        Random rand = new Random();

        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                m[i][j] = rand.nextInt(11) - 5;

        System.out.println("Macierz:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) System.out.printf("%3d", m[i][j]);
            System.out.println();
        }

        int[] min = new int[5];
        int[] max = new int[5];
        for (int j = 0; j < 5; j++) {
            min[j] = m[0][j];
            max[j] = m[0][j];
            for (int i = 1; i < 5; i++) {
                if (m[i][j] < min[j]) min[j] = m[i][j];
                if (m[i][j] > max[j]) max[j] = m[i][j];
            }
        }

        System.out.println("Minima kolumn:");
        for (int x : min) System.out.printf("%3d", x);
        System.out.println("\nMaksima kolumn:");
        for (int x : max) System.out.printf("%3d", x);
        System.out.println();
    }
}