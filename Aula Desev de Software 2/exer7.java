import java.util.Scanner;

public class exer7 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int numero;

        for(int i = 1; i <= 10; i++){
            System.out.print("Digite o " + i + "º número: ");
            numero = entrada.nextInt();

            if(numero % 2 == 0){
                System.out.println("O número " + numero + " é PAR");
            } else {
                System.out.println("O número " + numero + " é ÍMPAR");
            }
        }

        entrada.close();
    }
}