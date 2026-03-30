public class exec6 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Digite x1: ");
        double x1 = sc.nextDouble();
        System.out.println("Digite y1: ");
        double y1 = sc.nextDouble();
        System.out.println("Digite x2: ");
        double x2 = sc.nextDouble();
        System.out.println("Digite y2: ");
        double y2 = sc.nextDouble();
        double d = Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
        System.out.println("Ponto 1: (" + (int)x1 + "," + (int)y1 + ")");
        System.out.println("Ponto 2: (" + (int)x2 + "," + (int)y2 + ")");
        System.out.println("Distancia: " + (int)d);
    }
}