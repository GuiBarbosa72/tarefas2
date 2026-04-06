import java.util.Scanner;

    public class maior_menor {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int num1, num2, num3;

            System.out.print("Digite o primeiro número: ");
            num1 = sc.nextInt();
            System.out.print("Digite o segundo número: ");
            num2 = sc.nextInt();
            System.out.print("Digite o terceiro número: ");
            num3 = sc.nextInt();

            int maior = Math.max(num1, Math.max(num2, num3));
            int menor = Math.min(num1, Math.min(num2, num3));
            int soma = num1 + num2 + num3;
            double media = soma / 3.0;

            System.out.println("maior = " + maior);
            System.out.println("menor = " + menor);
            System.out.println("soma = " + soma);
            System.out.println("media = " + media);
        }
    }
