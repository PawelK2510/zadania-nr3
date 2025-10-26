import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj liczbę całkowitą: ");
        int liczba = sc.nextInt();

        int[] bity = new int[32];
        int wartosc = Math.abs(liczba);
        int i = 0;
        while (wartosc > 0 && i < 31) {
            bity[i++] = wartosc % 2;
            wartosc /= 2;
        }

        System.out.print("Liczba " + liczba + " binarnie: ");
        System.out.print((liczba < 0 ? "1." : "0."));
        for (int j = i - 1; j >= 0; j--) System.out.print(bity[j]);
        System.out.println();
    }
}