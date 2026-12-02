import java.util.Scanner;

public class PotenciaNumero {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // base
        int e = sc.nextInt(); // expoente
        long pot = 1;

        for (int i = 1; i <= e; i++) {
            pot *= n; // multiplica pela base 'n' a cada volta
        }

        System.out.println(pot);
        sc.close();
    }
}