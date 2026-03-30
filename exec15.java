import java.util.Scanner;



public class exec15 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Digite o tamanho da matriz quadrada: ");
        int n = sc.nextInt();
        int[][] matriz = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.println("Digite o elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }
        System.out.println("Diagonal principal:");
        for(int i = 0; i < n; i++){
            System.out.println(matriz[i][i]);
        }
    }
}
