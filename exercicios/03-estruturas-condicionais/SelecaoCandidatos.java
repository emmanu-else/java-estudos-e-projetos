
import java.util.Scanner;

public class SelecaoCandidatos {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== SELEÇÃO DE CANDIDATOS =====");

        System.out.println("\nInforme sua faixa de experiência:");
        System.out.println("[1] Menos de 2 anos");
        System.out.println("[2] Entre 2 e 5 anos");
        System.out.println("[3] Mais de 5 anos");
        System.out.print("Opção: ");

        int faixaExperiencia = teclado.nextInt();

        System.out.println("\nInforme sua categoria de atuação:");
        System.out.println("[A] Adulto");
        System.out.println("[C] Criança");
        System.out.println("[I] Idoso");
        System.out.print("Opção: ");

        char categoria = teclado.next().charAt(0);
        categoria = Character.toUpperCase(categoria);

        System.out.println("\n===== RESULTADO DA SELEÇÃO =====");

        if (faixaExperiencia < 1 || faixaExperiencia > 3 ||
            (categoria != 'A' && categoria != 'C' && categoria != 'I')) {

            System.out.println("Opção inválida.");

        } else if (faixaExperiencia == 2 &&
                   (categoria == 'C' || categoria == 'I')) {

            System.out.println("Candidato selecionado!");

        } else {

            System.out.println("Candidato não selecionado.");
        }

        teclado.close();
    }
}