import java.util.Scanner;

public class viagens {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a distância (km): ");
        double distancia = sc.nextDouble();

        double preco;

        if (distancia <= 200) {
            preco = distancia * 0.50;
        } else {
            preco = distancia * 0.45;
        }

        System.out.println("Preço da passagem: R$ " + preco);
    }
}