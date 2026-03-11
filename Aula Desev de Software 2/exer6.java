import java.util.Scanner;

public class exer6 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int numero;
        int soma = 0;

        for(int i = 1; i <= 5; i++){
            System.out.print("Digite o " + i + "º número: ");
            numero = entrada.nextInt();
            soma = soma + numero;
        }

        System.out.println("A soma de todos os números é: " + soma);

        entrada.close();
    }
}