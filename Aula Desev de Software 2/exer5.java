import java.util.Scanner;

public class exer5 {
    public static void main(String args[]) {
        Scanner entrada = new Scanner(System.in);
        int numero;
        System.out.println("Digite um numero positivo");
        numero = entrada.nextInt();
        while(numero >=0){
        System.out.println("Numero: " + numero);
        numero--;
        };

    };
};