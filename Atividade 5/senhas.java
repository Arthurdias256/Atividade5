import java.util.Scanner;

public class senhas {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int senhaCorreta = 1234;
        int tentativas = 0;
        int senhaDigitada;

        while (tentativas < 3) {
            System.out.print("Senha: ");
            senhaDigitada = scanner.nextInt();

            if (senhaDigitada == senhaCorreta) {
                System.out.println("Acesso permitido");
                scanner.close();
                return;
            }

            tentativas++;
        }

        System.out.println("Acesso bloqueado");
        scanner.close();
    }
}