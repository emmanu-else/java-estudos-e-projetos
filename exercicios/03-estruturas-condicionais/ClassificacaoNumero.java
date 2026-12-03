import java.util.Scanner;

public class ClassificacaoNumero {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== CLASSIFICAÇÃO DE NÚMEROS =====");

        System.out.print("Informe um número inteiro: ");
        int numero = teclado.nextInt();

        if (numero > 0) {
            System.out.println("O número informado é positivo.");
        } else if (numero < 0) {
            System.out.println("O número informado é negativo.");
        } else {
            System.out.println("O número informado é zero.");
        }

        teclado.close();
    }
}