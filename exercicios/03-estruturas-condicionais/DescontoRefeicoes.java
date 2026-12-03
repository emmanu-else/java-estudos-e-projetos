
import java.util.Scanner;

public class DescontoRefeicoes {
    public static void main(String[] args) {

        final double VALOR_REFEICAO = 18.00;
        final double VALOR_DESCONTO = 30.00;
        final double LIMITE_DESCONTO = 360.00;

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== DESCONTO EM REFEIÇÕES =====");

        System.out.print("Informe a quantidade de refeições consumidas: ");
        int quantidadeRefeicoes = teclado.nextInt();

        if (quantidadeRefeicoes <= 0) {
            System.out.println("Quantidade de refeições inválida.");
        } else {

            double subtotal = quantidadeRefeicoes * VALOR_REFEICAO;
            double desconto = 0.00;

            if (subtotal > LIMITE_DESCONTO) {
                desconto = VALOR_DESCONTO;
            }

            double valorTotal = subtotal - desconto;

            System.out.println("\n===== RESUMO DA CONTA =====");

            System.out.printf("Quantidade de refeições: %d%n", quantidadeRefeicoes);
            System.out.printf("Valor por refeição: R$ %.2f%n", VALOR_REFEICAO);
            System.out.printf("Subtotal: R$ %.2f%n", subtotal);
            System.out.printf("Desconto: R$ %.2f%n", desconto);
            System.out.printf("Valor total a pagar: R$ %.2f%n", valorTotal);
        }

        teclado.close();
    }
}