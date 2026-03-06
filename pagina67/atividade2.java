package pagina67;

import java.util.Scanner;

public class atividade2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

            System.out.println("Digite o primeiro Número: ");
            int num1 = input.nextInt();

            System.out.println("Digite o segundo Número: ");
            int num2 = input.nextInt();

            int mediain = num1/num2;
            float mediarest = (float) num1/num2;

            System.out.println("O valor da divisão inteira e divisão exata são, respectivamente: "
            + mediain + " e " + mediarest);

        input.close();
    }
}
