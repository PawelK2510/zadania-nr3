import java.util.Scanner;

public class Program6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj pierwszą liczbę: ");
        int a = sc.nextInt();
        System.out.print("Podaj drugą liczbę: ");
        int b = sc.nextInt();

        System.out.println("=== ZM ===");
        System.out.println("Suma: " + (a + b));
        System.out.println("Różnica: " + (a - b));

        System.out.println("=== ZU1 ===");
        System.out.println("Suma: " + (a + b));
        System.out.println("Różnica: " + (a - b));

        System.out.println("=== ZU2 ===");
        System.out.println("Suma: " + (a + b));
        System.out.println("Różnica: " + (a - b));
    }
}