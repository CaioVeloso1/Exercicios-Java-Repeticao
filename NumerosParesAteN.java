import java.util.Scanner;

public class NumerosParesAteN {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduza um numero N: ");
        int numero = sc.nextInt();

        for (int i = 0; i <= numero; i++){
            if (i % 2 == 0) {
                System.out.println(i);
                        }

            sc.close();
        }
    }
}
