
import java.util.Scanner;

public class CalculadoraIMC {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("===== CALCULADORA DE IMC =====");

        System.out.print("Informe seu peso em kg: ");
        double peso = teclado.nextDouble();

        System.out.print("Informe sua altura em metros: ");
        double altura = teclado.nextDouble();

        double imc = peso / (altura * altura);

        System.out.printf("Seu IMC é: %.2f kg/m²%n", imc);

        teclado.close();
    }
}