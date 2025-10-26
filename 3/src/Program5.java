import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj liczbę całkowitą: ");
        int liczba = sc.nextInt();

        String zm = toBinaryZM(liczba);
        String zu1 = toBinaryZU1(liczba);
        String zu2 = toBinaryZU2(liczba);

        System.out.println("ZM : " + zm);
        System.out.println("ZU1: " + zu1);
        System.out.println("ZU2: " + zu2);
    }

    static String toBinaryZM(int x) {
        String bin = Integer.toBinaryString(Math.abs(x));
        return (x < 0 ? "1." : "0.") + bin;
    }

    static String toBinaryZU1(int x) {
        String bin = Integer.toBinaryString(Math.abs(x));
        if (x >= 0) return "0." + bin;
        char[] arr = bin.toCharArray();
        for (int i = 0; i < arr.length; i++)
            arr[i] = (arr[i] == '0') ? '1' : '0';
        return "1." + new String(arr);
    }

    static String toBinaryZU2(int x) {
        if (x >= 0) return "0." + Integer.toBinaryString(x);
        int zu2 = (x & 0xFF); // 8-bit
        return "1." + String.format("%8s", Integer.toBinaryString(zu2)).replace(' ', '0');
    }
}