import java.util.Scanner;

public class exer3 {
    public static void main(String args[]) {
        Scanner entrada = new Scanner(System.in);

        int numero1;
        int numero2;
        int opcao;

        System.out.println("Digite o primeiro número:");
        numero1 = entrada.nextInt();

        System.out.println("Digite o segundo número:");
        numero2 = entrada.nextInt();

        System.out.println("Digite um número de 1 a 4 para as opções:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        opcao = entrada.nextInt();

        switch(opcao) {
            case 1:
                System.out.println("Soma: " + (numero1 + numero2));
                break;

            case 2:
                System.out.println("Subtração: " + (numero1 - numero2));
                break;

            case 3:
                System.out.println("Multiplicação: " + (numero1 * numero2));
                break;

            case 4:
                if(numero2 != 0) {
                    System.out.println("Divisão: " + (numero1 / numero2));
                } else {
                    System.out.println("Não é possível dividir por zero.");
                }
                break;

            default:
                System.out.println("Opção inválida");
        }

        entrada.close();
    }
}