import java.util.Scanner;

public class validar2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        String entrada = sc.nextLine();

        if (entrada.trim().isEmpty()) {
            System.out.println("Dado inválido");
        } else {
            int num = Integer.parseInt(entrada);
            System.out.println(num);
        }
    }
}