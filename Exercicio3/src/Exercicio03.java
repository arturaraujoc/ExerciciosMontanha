//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) throws Exception {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Quantos dolares você possui?: ");
        double dolar = leitor.nextDouble();
        double real = dolar*4.95;
        System.out.printf("Você possui R$%.2f", + real);
    }
}
