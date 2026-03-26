import java.util.Scanner;

public class gorjeta {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double gorjeta;
        double total = 0;

        System.out.print("Gorjeta: ");
        gorjeta = scanner.nextDouble();

        while (gorjeta != 0) {
            total += gorjeta;

            System.out.print("Gorjeta: ");
            gorjeta = scanner.nextDouble();
        }

        System.out.println("Total de gorjetas: " + total);

        scanner.close();
    }
}