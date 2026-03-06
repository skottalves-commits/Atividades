package pagina67;

import java.util.Scanner;

public class atividade1 {
    public static void main(String[]args){
        Scanner entrada = new Scanner(System.in);

            System.out.println("Digite o primeiro Número: ");
            int num1 = entrada.nextInt();

            System.out.println("Digite o segundo Número: ");
            int num2 = entrada.nextInt();

            System.out.println("Digite o Terceirio");
            int num3 = entrada.nextInt();

            float media = (num1 + num2 + num3)/3.0f;

            System.out.println("A média entre os três valores é: " + media + " • ᴗ •");

        entrada.close();
    }
}
