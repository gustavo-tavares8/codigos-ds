import java.util.Scanner;


public class exec13 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Digite o valor de x: ");
        int x = sc.nextInt();
        System.out.println("Digite o valor de Y (expoente): ");
        int y = sc.nextInt();
        long resultado = 1;
        for(int i = 0; i < y; i++){
            resultado *= x;
        }
        System.out.println(x + " elevado a " + y + " = " + resultado);
    }
}