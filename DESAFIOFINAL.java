import java.util.Scanner;

public class DESAFIOFINAL {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Digite a data no formato ddmmaaaa: ");
        int data = sc.nextInt();

        int dia = data / 1000000;
        int mes = (data / 10000) % 100;
        int ano = data % 10000;

        int[] diasMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        int totalDias = 0;

        for(int a = 1990; a < ano; a++){
            if((a % 4 == 0 && a % 100 != 0) || a % 400 == 0){
                totalDias += 366;
            }else{
                totalDias += 365;
            }
        }

        if((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0){
            diasMes[1] = 29;
        }

        for(int m = 0; m < mes - 1; m++){
            totalDias += diasMes[m];
        }

        totalDias += dia - 1;

        // 01/01/1990 = segunda-feira = indice 1
        String[] semana = {"domingo", "segunda-feira", "terca-feira",
                           "quarta-feira", "quinta-feira", "sexta-feira", "sabado"};
        int diaSemana = (totalDias + 1) % 7;

        System.out.println(semana[diaSemana]);
    }
}