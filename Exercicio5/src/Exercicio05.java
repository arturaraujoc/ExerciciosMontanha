//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite sua primeira nota: ");
        double nota1 = entrada.nextDouble();
        System.out.println("Digite sua segunda nota: ");
        double nota2 = entrada.nextDouble();
        System.out.println("Digite sua terceira nota: ");
        double nota3 = entrada.nextDouble();
        double media = (nota1 + nota2 + nota3) / 3;
        System.out.printf("A média das notas é: %.2f", + media);
    }
}
