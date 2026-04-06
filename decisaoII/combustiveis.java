import java.util.Scanner;

public class combustiveis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double litros;
        char tipo;

        System.out.print("Litros: ");
        litros = sc.nextDouble();
        System.out.print("Tipo (A/G): ");
        tipo = sc.next().toUpperCase().charAt(0);

        double preco = 0;

        if (tipo == 'A') {
            preco = litros * 2.89;
            preco *= (litros <= 20) ? 0.97 : 0.95;
        } else if (tipo == 'G') {
            preco = litros * 4.95;
            preco *= (litros <= 20) ? 0.96 : 0.94;
        }

        System.out.println("Total: R$ " + preco);
    }
}