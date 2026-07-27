import java.util.Scanner;
import java.util.Locale;

public class PerimeterArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        if (sc.hasNextDouble()) {
            double r = sc.nextDouble();

            double pi = 3.14;

            double chuVi = 2 * r * pi;
            double dienTich = r * r * pi;

            System.out.printf(Locale.US, "%.3f %.3f\n", chuVi, dienTich);
        }
        sc.close();
    }
}
