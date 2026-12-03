
import java.util.Scanner;

public class VerificarNumeroPar
{
	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

		int numero;
		boolean temPar= false;

		do {

			System.out.println("Digite um número: ");
			numero = input.nextInt();

			if (numero == 0) {

				break;
			}


			if (numero < 0) {

				System.out.println("O número deve ser positivo");

				continue;
			}

			if (numero % 2 == 0) {

				temPar = true;
			}


		} while (true);

		if (temPar == true) {
			System.out.println("A sequência tem número par");

		} else {

			System.out.println("Não tem número par na sequência");
		}

input.close();

	}
}
