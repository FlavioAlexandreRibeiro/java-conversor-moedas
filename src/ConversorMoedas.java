import java.util.Scanner;

public class ConversorMoedas {

    private static final double DOLAR = 5.00;
    private static final double EURO = 6.00;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("      CONVERSOR DE MOEDAS");
        System.out.println("=================================");
        System.out.println("1 - Real para Dólar");
        System.out.println("2 - Dólar para Real");
        System.out.println("3 - Real para Euro");
        System.out.println("4 - Euro para Real");
        System.out.println("=================================");

        System.out.print("Escolha uma opção: ");
        int opcao = scanner.nextInt();

        System.out.print("Digite o valor: ");
        double valor = scanner.nextDouble();

        double resultado;

        switch (opcao) {

            case 1:
                resultado = valor / DOLAR;
                System.out.printf("%nR$ %.2f = US$ %.2f%n", valor, resultado);
                break;

            case 2:
                resultado = valor * DOLAR;
                System.out.printf("%nUS$ %.2f = R$ %.2f%n", valor, resultado);
                break;

            case 3:
                resultado = valor / EURO;
                System.out.printf("%nR$ %.2f = € %.2f%n", valor, resultado);
                break;

            case 4:
                resultado = valor * EURO;
                System.out.printf("%n€ %.2f = R$ %.2f%n", valor, resultado);
                break;

            default:
                System.out.println("\nOpção inválida!");
        }

        scanner.close();
    }
}