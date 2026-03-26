// Caio Augusto Vicente da Cruz
// 1261936785

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int numero = 1;
        int soma = 0;

        while (numero != 0) {

        System.out.print("Digite um número (0 para encerrar): ");
        numero = scanner.nextInt();

            if (numero != 0) {
            soma += numero;
            }

        }
        System.out.println("Soma total: " + soma);

        scanner.close();
    }
}
