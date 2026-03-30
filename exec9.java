import java.util.Scanner;

public class exec9 {
   

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Digite o lado A: ");
        int a = sc.nextInt();
        System.out.println("Digite o lado B: ");
        int b = sc.nextInt();
        System.out.println("Digite o lado C: ");
        int c = sc.nextInt();
        if(a == b && b == c){
            System.out.println("Triangulo Equilatero");
        }else if(a == b || b == c || a == c){
            System.out.println("Triangulo Isosceles");
        }else{
            System.out.println("Triangulo Escaleno");
        }
    }
}