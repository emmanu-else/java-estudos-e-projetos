
public class CalculoDesconto {
    public static void main(String[] args) {

        double precoProduto = 100;
        double percentualDesconto = 10;

        double valorDesconto = precoProduto * percentualDesconto / 100;
        double precoComDesconto = precoProduto - valorDesconto;

        System.out.println("===== CÁLCULO DE DESCONTO =====");

        System.out.printf("Preço original: R$ %.2f%n", precoProduto);
        System.out.printf("Percentual de desconto: %.0f%%%n", percentualDesconto);
        System.out.printf("Valor do desconto: R$ %.2f%n", valorDesconto);
        System.out.printf("Preço final: R$ %.2f%n", precoComDesconto);
    }
}
    

	