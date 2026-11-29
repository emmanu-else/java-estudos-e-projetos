
public class ConversaoDeTempo {
    public static void main(String[] args) {

        double horas = 12;

        double minutos = horas * 60;
        double segundos = minutos * 60;

        System.out.println("===== CONVERSÃO DE TEMPO =====");

        System.out.printf("Quantidade de horas: %.2f%n", horas);
        System.out.printf("Equivalente em minutos: %.2f%n", minutos);
        System.out.printf("Equivalente em segundos: %.2f%n", segundos);
    }
}