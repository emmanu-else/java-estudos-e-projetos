
public class CelsiusParaFahrenheit {
    public static void main(String[] args) {

        double celsius = 20;

        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        System.out.println("===== CONVERSÃO DE TEMPERATURA =====");

        System.out.printf("Temperatura original: %.2f °C%n", celsius);
        System.out.printf("Temperatura convertida: %.2f °F%n", fahrenheit);
    }
}