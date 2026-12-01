

import java.util.Scanner;

public class CalculoReembolso {
    public static void main(String[] args) {

        final double REEMBOLSO_DIARIO_PACIENTE = 30.00;
        final double REEMBOLSO_DIARIO_ACOMPANHANTE = 15.00;

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== CÁLCULO DE REEMBOLSO HOSPITALAR =====");

        System.out.print("Informe a quantidade de dias de internação: ");
        int diasInternacao = teclado.nextInt();

        double reembolsoPaciente = REEMBOLSO_DIARIO_PACIENTE * diasInternacao;
        double reembolsoAcompanhante = REEMBOLSO_DIARIO_ACOMPANHANTE * diasInternacao;

        double valorTotalReembolso = reembolsoPaciente + reembolsoAcompanhante;

        System.out.println("\n===== RESUMO DO REEMBOLSO =====");

        System.out.printf("Dias de internação: %d%n", diasInternacao);
        System.out.printf("Reembolso do paciente: R$ %.2f%n", reembolsoPaciente);
        System.out.printf("Reembolso do acompanhante: R$ %.2f%n", reembolsoAcompanhante);
        System.out.printf("Reembolso total: R$ %.2f%n", valorTotalReembolso);

        teclado.close();
    }
}