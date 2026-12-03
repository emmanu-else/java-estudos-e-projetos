
import java.util.Scanner;

public class VerificacaoDeCompra {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== VERIFICAÇÃO DE COMPRA =====");

        System.out.print("Informe o nome do produto: ");
        String nomeProduto = teclado.nextLine();

        System.out.print("Informe o preço unitário: R$ ");
        double precoProduto = teclado.nextDouble();

        System.out.print("Informe a quantidade desejada: ");
        int quantidadeComprada = teclado.nextInt();

        System.out.print("Informe o valor disponível: R$ ");
        double valorDisponivel = teclado.nextDouble();

        if (precoProduto <= 0 || quantidadeComprada <= 0 ||
            valorDisponivel < 0) {

            System.out.println("Dados da compra inválidos.");

        } else {

            double valorTotal = precoProduto * quantidadeComprada;

            System.out.println("\n===== RESUMO DA COMPRA =====");

            System.out.println("Produto: " + nomeProduto);
            System.out.printf("Preço unitário: R$ %.2f%n", precoProduto);
            System.out.printf("Quantidade: %d%n", quantidadeComprada);
            System.out.printf("Valor total: R$ %.2f%n", valorTotal);
            System.out.printf("Valor disponível: R$ %.2f%n", valorDisponivel);

            if (valorDisponivel >= valorTotal) {

                double saldoRestante = valorDisponivel - valorTotal;

                System.out.println("Compra possível!");
                System.out.printf("Saldo restante: R$ %.2f%n", saldoRestante);

            } else {

                double valorFaltante = valorTotal - valorDisponivel;

                System.out.println("Saldo insuficiente.");
                System.out.printf("Valor faltante: R$ %.2f%n", valorFaltante);
            }
        }

        teclado.close();
    }
}