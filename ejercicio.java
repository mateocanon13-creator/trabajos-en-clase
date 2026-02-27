import java.util.Scanner;

public class NumeroPositivoNegativo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número real: ");

        try {
            double numero = scanner.nextDouble();

            if (numero > 0) {
                System.out.println("El número es positivo.");
            } else if (numero < 0) {
                System.out.println("El número es negativo.");
            } else {
                System.out.println("El número es cero.");
            }

        } catch (Exception e) {
            System.out.println("Por favor, ingrese un número válido.");
        }

        scanner.close();
    }
}