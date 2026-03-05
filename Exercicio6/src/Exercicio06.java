//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o valor da altura do retangulo (em cm): ");
        double altura = entrada.nextDouble();
        System.out.println("Digite o valor da base do retangulo (em cm): ");
        double base = entrada.nextDouble();
        double area = altura * base;
        System.out.println("A area do retangulo é: " + area + "cm²");
    }
}
