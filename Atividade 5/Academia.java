import java.util.Scanner;

public class Academia {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int idade;
        int acessosPermitidos = 0;
        int acessosNegados = 0;

        System.out.print("Idade: ");
        idade = scanner.nextInt();

        while (idade != -1) {

            if (idade >= 16) {
                acessosPermitidos++;
            } else {
                acessosNegados++;
            }

            System.out.print("Idade: ");
            idade = scanner.nextInt();
        }

        System.out.println("Acessos permitidos: " + acessosPermitidos);
        System.out.println("Acessos negados: " + acessosNegados);

        scanner.close();
    }
}