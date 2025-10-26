import java.util.Scanner;

public class Program9 {
    static int nwd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj liczbę (>0): ");
        int n = sc.nextInt();

        boolean[][] a = new boolean[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = nwd(i + 1, j + 1) == 1;

        System.out.print("   ");
        for (int i = 1; i <= n; i++) System.out.printf("%3d", i);
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.printf("%3d", i + 1);
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] ? "  +" : "  .");
            }
            System.out.println();
        }
    }
}