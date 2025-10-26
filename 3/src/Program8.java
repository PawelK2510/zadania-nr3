import java.util.Scanner;

public class Program8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj dzielną: ");
        int A = sc.nextInt();
        System.out.print("Podaj dzielnik: ");
        int B = sc.nextInt();

        if (B == 0) {
            System.out.println("Nie można dzielić przez zero!");
            return;
        }

        int q = 0;
        int r = A;

        while (r >= B) {
            r -= B;
            q++;
        }

        System.out.println("Wynik dzielenia porównawczego:");
        System.out.println("Iloraz: " + q + ", reszta: " + r);

        System.out.println("Wynik nierestytucyjny (A/B): " + (A / B));
    }
}