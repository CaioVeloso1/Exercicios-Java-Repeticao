import java.util.Locale;
import java.util.Scanner;

public class MediaN {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double soma = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("Escolha um numero: ");
            soma += sc.nextDouble();
        }

        System.out.printf("%.2f%n", soma / n);
        sc.close();
    }
}