import java.util.Scanner;


public class exec8 {

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Digite o valor de A: ");
        int a = sc.nextInt();
        System.out.println("Digite o valor de B: ");
        int b = sc.nextInt();
        int maior = (a > b) ? a : b;
        System.out.println("Valor de A: " + a);
        System.out.println("Valor de B: " + b);
        System.out.println("Maior: " + maior);
    }
}