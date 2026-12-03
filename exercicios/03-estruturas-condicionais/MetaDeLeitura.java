
import java.util.Scanner;

public class MetaDeLeitura {
    public static void main(String[] args) {

        final int META_LEITURA = 20;
        final int META_SUPERADA = 35;

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== META DE LEITURA =====");

        System.out.print("Informe a quantidade de livros lidos: ");
        int livrosLidos = teclado.nextInt();

        if (livrosLidos < 0) {
            System.out.println("Quantidade de livros inválida.");
        } else if (livrosLidos >= META_SUPERADA) {
            System.out.println("Parabéns! Você superou sua meta de leitura.");
        } else if (livrosLidos >= META_LEITURA) {
            System.out.println("Muito bem! Você atingiu sua meta de leitura.");
        } else {
            System.out.println("Continue lendo! Você ainda pode atingir sua meta.");
        }

        teclado.close();
    }
}