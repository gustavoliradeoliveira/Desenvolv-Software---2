import java.util.Scanner;

public class exer4 {
    public static void main(String args[]) {
        Scanner entrada = new Scanner(System.in);

        double nota1;
        double nota2;
        double nota3;
        double soma = 0;
        double media;

        System.out.println("Digite o primeiro número:");
        nota1 = entrada.nextDouble();

        System.out.println("Digite o segundo número:");
        nota2 = entrada.nextDouble();

        System.out.println("Digite o terceiro número:");
        nota3 = entrada.nextDouble();
        
        soma = nota1 + nota2 + nota3;
        if((soma / 3) > 6){
            System.out.print("Aprovado");
        }else if((soma / 3) <=6){
            System.out.print("Recuperação");
        }else{
            System.out.print("Reprovado");
        }

        entrada.close();
    }
}