import java.util.Random;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Program1 {
    public static void main(String[] args) {
        int n = 10;
        int[] tab = new int[n];
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            tab[i] = rand.nextInt(21) - 10;
        }

        System.out.print("Wylosowane liczby: ");
        for (int x : tab) System.out.print(x + " ");
        System.out.println();

        int min = tab[0], max = tab[0], sum = 0;
        for (int x : tab) {
            if (x < min) min = x;
            if (x > max) max = x;
            sum += x;
        }

        double avg = sum / (double) n;
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.getDefault());
        symbols.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("0.00", symbols);
        String avgStr = df.format(avg);

        int less = 0, greater = 0;
        for (int x : tab) {
            if (x < avg) less++;
            else if (x > avg) greater++;
        }

        System.out.println("Min: " + min + ", max: " + max);
        System.out.println("Średnia: " + avgStr);
        System.out.println("Mniejszych od śr.: " + less);
        System.out.println("Większych od śr.: " + greater);

        System.out.println("Liczby w odwrotnej kolejności:");
        for (int i = n - 1; i >= 0; i--) System.out.print(tab[i] + " ");
        System.out.println();
    }
}