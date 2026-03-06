package pagina67;

import java.util.Scanner;

public class atividade3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float salarioFix = 1632;

        System.out.println("Quantos carros foram vendidos por você este mês, André?: ");
        int ncarros = input.nextInt();

        float valorTotaldeVendas = 0;

        for (int i = 1; i <= ncarros; i++) {
            System.out.println("Qual o valor do carro? ");
            float carValue = input.nextFloat();

            valorTotaldeVendas += carValue;
        }

        System.out.println("Qual a comissão fixa pago por carro vendido?: ");
        float comissaoFix = input.nextFloat();

        double comissao5 = valorTotaldeVendas * 0.05;
        double salarioFinal = valorTotaldeVendas + (ncarros * comissaoFix) + comissao5;

        System.out.println("Quantidade de carros: " + ncarros);
        System.out.println("Valor total das vendas: " +  valorTotaldeVendas + " + 5% = " + comissao5);
        System.out.println("Salário fixo: " +  salarioFix);
        System.out.println("Comissão fixa por carro vendido:" +   comissaoFix);
        System.out.println("Salário Final: " + salarioFinal);

        input.close();
    }
}