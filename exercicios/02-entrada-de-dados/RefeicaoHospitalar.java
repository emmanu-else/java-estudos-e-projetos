

import java.util.Scanner;

public class RefeicaoHospitalar {
    public static void main(String[] args) {

        final double CUSTO_POR_REFEICAO = 9.30;

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== REFEIÇÕES HOSPITALARES =====");

        System.out.print("Informe a quantidade de pacientes: ");
        int quantidadePacientes = teclado.nextInt();

        System.out.print("Informe a quantidade de acompanhantes: ");
        int quantidadeAcompanhantes = teclado.nextInt();

        int quantidadeRefeicoes = quantidadePacientes + quantidadeAcompanhantes;
        double custoTotal = quantidadeRefeicoes * CUSTO_POR_REFEICAO;

        System.out.println("\n===== RESUMO =====");

        System.out.printf("Quantidade de refeições: %d%n", quantidadeRefeicoes);
        System.out.printf("Custo por refeição: R$ %.2f%n", CUSTO_POR_REFEICAO);
        System.out.printf("Custo total: R$ %.2f%n", custoTotal);

        teclado.close();
    }
}