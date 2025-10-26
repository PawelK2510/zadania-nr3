import java.util.Scanner;

public class Program7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj pierwszą liczbę (mnożna): ");
        int M = sc.nextInt();
        System.out.print("Podaj drugą liczbę (mnożnik): ");
        int Q = sc.nextInt();

        int wynik = boothMultiply(M, Q);
        System.out.println("Wynik mnożenia metodą Booth’a: " + wynik);
    }

    static int boothMultiply(int M, int Q) {
        int A = 0;
        int Q_1 = 0;
        int count = 8;

        while (count > 0) {
            int q0 = Q & 1;
            if (q0 == 1 && Q_1 == 0) A = A - M;
            else if (q0 == 0 && Q_1 == 1) A = A + M;

            int temp = (A & 1);
            A >>= 1;
            if ((Q & 1) == 1) A |= 0x80;
            Q >>= 1;
            if (temp == 1) Q |= 0x80;
            Q_1 = q0;
            count--;
        }
        return Q;
    }
}