
public class TaxaDeServico {
    public static void main(String[] args) {

        double valorRefeicao = 85;
        double percentualServico = 10;

        double valorServico = valorRefeicao * percentualServico / 100;
        double totalConta = valorRefeicao + valorServico;

        System.out.println("===== CONTA DO RESTAURANTE =====");

        System.out.printf("Valor da refeição: R$ %.2f%n", valorRefeicao);
        System.out.printf("Taxa de serviço: %.0f%%%n", percentualServico);
        System.out.printf("Valor do serviço: R$ %.2f%n", valorServico);
        System.out.printf("Total da conta: R$ %.2f%n", totalConta);
    }
}