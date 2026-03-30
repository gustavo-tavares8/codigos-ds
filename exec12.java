import java.util.Scanner;


public class exec12 {
    
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Digite um numero: ");
        int n = sc.nextInt();
        long fatorial = 1;
        for(int i = 1; i <= n; i++){
            fatorial *= i;
        }
        System.out.println("Fatorial de " + n + " = " + fatorial);
    }
}