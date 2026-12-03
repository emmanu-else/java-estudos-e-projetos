
import java.util.Scanner;

public class LimiteVelocidade {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== VERIFICAÇÃO DE VELOCIDADE =====");

        System.out.print("Informe a velocidade do veículo (km/h): ");
        int velocidadeVeiculo = teclado.nextInt();

        System.out.print("Informe o limite de velocidade da via (km/h): ");
        int limiteVelocidade = teclado.nextInt();

        if (velocidadeVeiculo > limiteVelocidade) {
            int excessoVelocidade = velocidadeVeiculo - limiteVelocidade;

            System.out.println("Velocidade acima do permitido.");
            System.out.printf("Excesso de velocidade: %d km/h%n", excessoVelocidade);
        } else {
            System.out.println("Velocidade dentro do limite permitido.");
        }

        teclado.close();
    }
}