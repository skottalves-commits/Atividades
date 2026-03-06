package pagina68;

import java.util.Scanner;

public class atividade3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Eu vou te pedir 3 valores, que só podem ser inteiros");
        System.out.println();

        System.out.print("Digite um valor inteiro: ");
        int valor1 = input.nextInt();

        System.out.print("Digite um segundo valor inteiro: ");
        int valor2 = input.nextInt();

        System.out.print("Digite o terceiro valor: ");
        int valor3 = input.nextInt();

        if (valor1 < valor2 && valor2 < valor3) {
            System.out.println(valor1 + " " + valor2 + " " + valor3);
        }

        else if (valor1 < valor3 && valor3 < valor2) {
            System.out.println(valor1 + " " + valor3 + " " + valor2);
        }

        else if (valor2 < valor1 && valor1 < valor3) {
            System.out.println(valor2 + " " + valor1 + " " + valor3);
        }

        else if (valor2 < valor3 && valor3 < valor1) {
            System.out.println(valor2 + " " + valor3 + " " + valor1);
        }

        else if (valor3 < valor2 && valor2 < valor1) {
            System.out.println(valor3 + " " + valor2 + " " + valor1);
        }

        else if (valor3 < valor1 && valor1 < valor2) {
            System.out.println(valor3 + " " + valor1 + " " + valor2);
        }



    }
}