
public class ConversaoDeMedidas {
    public static void main(String[] args) {

        double metros = 150;

        double centimetros = metros * 100;
        double milimetros = metros * 1000;

        System.out.println("===== CONVERSÃO DE MEDIDAS =====");

        System.out.printf("Medida original: %.2f m%n", metros);
        System.out.printf("Centímetros: %.2f cm%n", centimetros);
        System.out.printf("Milímetros: %.2f mm%n", milimetros);
    }
}