
public class CustoAbastecimento {
    public static void main(String[] args) {

        double precoPorLitro = 5.20;
        double litrosAbastecidos = 20.50;

        double valorTotal = precoPorLitro * litrosAbastecidos;

        System.out.println("===== CÁLCULO DE ABASTECIMENTO =====");

        System.out.printf("Preço por litro: R$ %.2f%n", precoPorLitro);
        System.out.printf("Quantidade abastecida: %.2f litros%n", litrosAbastecidos);
        System.out.printf("Valor total: R$ %.2f%n", valorTotal);
    }
}
