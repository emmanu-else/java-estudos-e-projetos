
public class VelocidadeMedia {
    public static void main(String[] args) {

        double distanciaPercorrida = 150;
        double tempoGasto = 1.5;

        double velocidadeMedia = distanciaPercorrida / tempoGasto;

        System.out.println("===== CÁLCULO DA VELOCIDADE MÉDIA =====");

        System.out.println("Distância percorrida: " + distanciaPercorrida + " km");
        System.out.println("Tempo gasto: " + tempoGasto + " horas");

        System.out.println("Fórmula: distância / tempo");

        System.out.printf("Velocidade média: %.2f km/h%n", velocidadeMedia);
    }
}