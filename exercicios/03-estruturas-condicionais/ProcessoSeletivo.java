
import java.util.Scanner;

public class ProcessoSeletivo {
    public static void main(String[] args) {

        final int EXPERIENCIA_MINIMA = 3;
        final int EXPERIENCIA_MAXIMA = 4;

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== PROCESSO SELETIVO =====");

        System.out.print("Há quantos anos você atua como docente? ");
        int anosExperiencia = teclado.nextInt();

        if (anosExperiencia < 0) {
            System.out.println("Tempo de experiência inválido.");
        } else if (anosExperiencia >= EXPERIENCIA_MINIMA &&
                   anosExperiencia <= EXPERIENCIA_MAXIMA) {

            System.out.println("Candidato selecionado para o processo seletivo.");

        } else {
            System.out.println("Candidato não atende aos critérios de seleção.");
        }

        teclado.close();
    }
}
