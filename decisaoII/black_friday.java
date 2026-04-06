import java.util.Scanner;

public class black_friday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double preco;
        int opcao;

        System.out.print("Preço total: ");
        preco = sc.nextDouble();

        System.out.println("1- Espécie (10%)");
        System.out.println("2- Débito (5%)");
        System.out.println("3- Crédito (3%)");
        System.out.println("4- PIX (7.5%)");
        opcao = sc.nextInt();

        double desconto = 0;

        switch (opcao) {
            case 1: desconto = 0.10; break;
            case 2: desconto = 0.05; break;
            case 3: desconto = 0.03; break;
            case 4: desconto = 0.075; break;
            default: System.out.println("Opção inválida!");
        }

        double total = preco - (preco * desconto);
        System.out.println("Total a pagar: R$ " + total);
    }
}