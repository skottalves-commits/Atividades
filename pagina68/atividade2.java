package pagina68;

import java.util.Scanner;

public class atividade2 {
    public static void main(String[] args) {

            int num = 1;

            while (num <= 10){

            int multiplicador = 1;

            while (multiplicador <= 10) {
                System.out.println(num + " x " + multiplicador + " = " + (num * multiplicador));
                multiplicador++;
            }

            System.out.println();
            num++;
        }

    }
}
