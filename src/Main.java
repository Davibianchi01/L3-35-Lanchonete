import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int codigo;
        int quantidade;
        double totalGeral = 0;

        while (true) {
            System.out.print("Digite o código do item (ou 0 para encerrar): ");
            codigo = scanner.nextInt();

            if (codigo == 0) {
                break;
            }

            System.out.print("Digite a quantidade: ");
            quantidade = scanner.nextInt();

            double valorItem = 0;

            switch (codigo) {
                case 100:
                    valorItem = 1.20 * quantidade;
                    break;
                case 101:
                    valorItem = 1.30 * quantidade;
                    break;
                case 102:
                    valorItem = 1.50 * quantidade;
                    break;
                case 103:
                    valorItem = 1.20 * quantidade;
                    break;
                case 104:
                    valorItem = 1.30 * quantidade;
                    break;
                case 105:
                    valorItem = 1.00 * quantidade;
                    break;
                default:
                    System.out.println("Código inválido!");
                    continue;
            }

            totalGeral += valorItem;
            System.out.printf("Valor do item: R$ %.2f\n", valorItem);
        }

        System.out.printf("Total geral: R$ %.2f\n", totalGeral);
    }
}
