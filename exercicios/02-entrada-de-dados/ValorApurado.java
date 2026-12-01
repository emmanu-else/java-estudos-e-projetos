
import java.util.Scanner;

public class ValorApurado {
    public static void main(String[] args) {

        final double PRECO_COXINHA = 5.00;
        final double PRECO_PASTEL = 6.00;

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== CONTROLE DE VENDAS =====");

        System.out.print("Informe o custo dos ingredientes: R$ ");
        double custoIngredientes = teclado.nextDouble();

        System.out.print("Informe a quantidade de coxinhas vendidas: ");
        int quantidadeCoxinhas = teclado.nextInt();

        System.out.print("Informe a quantidade de pastéis vendidos: ");
        int quantidadePasteis = teclado.nextInt();

        double faturamentoCoxinhas = quantidadeCoxinhas * PRECO_COXINHA;
        double faturamentoPasteis = quantidadePasteis * PRECO_PASTEL;

        double faturamentoTotal = faturamentoCoxinhas + faturamentoPasteis;
        double lucro = faturamentoTotal - custoIngredientes;

        System.out.println("\n===== RESUMO FINANCEIRO =====");

        System.out.printf("Venda de coxinhas: R$ %.2f%n", faturamentoCoxinhas);
        System.out.printf("Venda de pastéis: R$ %.2f%n", faturamentoPasteis);
        System.out.printf("Faturamento total: R$ %.2f%n", faturamentoTotal);
        System.out.printf("Custo dos ingredientes: R$ %.2f%n", custoIngredientes);
        System.out.printf("Lucro: R$ %.2f%n", lucro);

        teclado.close();
    }
}