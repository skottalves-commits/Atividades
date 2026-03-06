package pagina68;

import java.util.Scanner;

public class atividade1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

            System.out.println("Digite um número qualquer da sua cabeça (Tanto negativo quanto positivo: ");
            int num = input.nextInt();

            if (num > 0) {
               System.out.println("Parabéns! É positivo!");
            }
            else if (num < 0) {
                System.out.println("Seu zero à esquerda!");
            }
            else {
                System.out.println("Nem um, nem outro");
            }
        input.close();
    }
}
