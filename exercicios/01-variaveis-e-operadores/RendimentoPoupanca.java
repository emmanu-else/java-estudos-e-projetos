
public class RendimentoPoupanca {
    public static void main(String[] args) {

        double valorDeposito = 500.00;
        double percentualJuros = 0.05;

        double valorRendimento = valorDeposito * percentualJuros / 100;
        double saldoFinal = valorDeposito + valorRendimento;

        System.out.println("===== RENDIMENTO DA POUPANÇA =====");

        System.out.printf("Depósito inicial: R$ %.2f%n", valorDeposito);
        System.out.printf("Taxa de juros mensal: %.2f%%%n", percentualJuros);
        System.out.printf("Rendimento mensal: R$ %.2f%n", valorRendimento);
        System.out.printf("Saldo final: R$ %.2f%n", saldoFinal);
    }
}
