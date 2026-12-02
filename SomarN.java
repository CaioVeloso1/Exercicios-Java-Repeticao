import java.util.Scanner;

public class SomarN {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Quantos numeros você quer somar: ");
        int N = sc.nextInt();

        int soma = 0;

        for (int i = 1; i <= N; i++) {
            System.out.println("Digite um numero: ");
            int num = sc.nextInt();
            soma = soma + num;
        }

        System.out.println("Soma total: " + soma);
    }
}
