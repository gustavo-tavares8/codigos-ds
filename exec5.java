import java.util.Scanner;

public class exec5{

 public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Digite a velocidade (km/h): ");
        double velocidade = sc.nextDouble();
        System.out.println("Digite o tempo da viagem (horas): ");
        double tempo = sc.nextDouble();
        double distancia = velocidade * tempo;
        System.out.println("Velocidade: " + velocidade + " km/h");
        System.out.println("Tempo da viagem: " + tempo + " horas");
        System.out.println("Distancia percorrida: " + distancia + " km");
    }
}

