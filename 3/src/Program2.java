import java.util.Random;

public class Program2 {
    public static void main(String[] args) {
        int n = 20;
        int[] tab = new int[n];
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            tab[i] = rand.nextInt(10) + 1;
        }

        System.out.print("Wylosowane liczby: ");
        for (int x : tab) System.out.print(x + " ");
        System.out.println();

        int[] count = new int[11]; // indeks 1–10
        for (int x : tab) count[x]++;

        System.out.println("Wystąpienia:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " - " + count[i]);
        }
    }
}