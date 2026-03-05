//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) throws Exception {
    
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        double valorx = leitor.nextDouble();
        System.out.println("Digite outro numero: ");
        double valory = leitor.nextDouble();
        double restoDivisao = valorx % valory;
        System.out.println("O resto da divisão dos dois valores é: " + restoDivisao);
    }
}
