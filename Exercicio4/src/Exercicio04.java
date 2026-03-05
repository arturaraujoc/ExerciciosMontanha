//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) throws Exception {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Qual seu salario?: ");
        double salario = leitor.nextDouble();
        double salarioReajuste = salario + (salario*7/100);
        System.out.println("Seu salario com o reajuste de 7% é: " + salarioReajuste);
    }
}
