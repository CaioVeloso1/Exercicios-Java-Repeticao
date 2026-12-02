import java.util.Scanner;

public class Contar1ateN {

    public static void main (String[] args){

        Scanner sc = new Scanner (System.in);

        System.out.println("Digite qualquer numero: ");
        int numeroN = sc.nextInt();

        for ( int i = 1; i <= numeroN; i++){
            System.out.println(i);
        }
    }
}
