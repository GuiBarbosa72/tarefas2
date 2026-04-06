import java.util.Scanner;

public class grandezas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcao;

        System.out.println("******************************");
        System.out.println("CÁLCULO DE GRANDEZAS ELÉTRICAS");
        System.out.println("******************************");
        System.out.println("1. Tensão (em Volt)");
        System.out.println("2. Resistência (em Ohm)");
        System.out.println("3. Corrente (em Ampére)");
        System.out.println("4. Sair");
        System.out.print("Escolha: ");
        opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.print("Resistência: ");
                double R = sc.nextDouble();
                System.out.print("Corrente: ");
                double I = sc.nextDouble();
                System.out.println("Tensão = " + (R * I));
                break;

            case 2:
                System.out.print("Tensão: ");
                double U = sc.nextDouble();
                System.out.print("Corrente: ");
                double I2 = sc.nextDouble();
                System.out.println("Resistência = " + (U / I2));
                break;

            case 3:
                System.out.print("Tensão: ");
                double U2 = sc.nextDouble();
                System.out.print("Resistência: ");
                double R2 = sc.nextDouble();
                System.out.println("Corrente = " + (U2 / R2));
                break;

            case 4:
                System.out.println("Saindo...");
                break;

            default:
                System.out.println("Opção inválida!");
        }
    }
}
