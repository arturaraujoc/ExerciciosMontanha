//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) throws Exception {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        double valorx = leitor.nextDouble();
        System.out.println("Digite outro numero: ");
        double valory = leitor.nextDouble();
        double soma = valorx + valory;
        System.out.println("A soma dos valores é: " + soma);
        double subtracao = valorx - valory;
        System.out.println("A subtração dos valores é: " + subtracao);
        double multiplicacao = valorx * valory;
        System.out.println("O produto entre os valores é: " + multiplicacao);
        double divisao = valorx / valory;
        System.out.println("A divisão dos valores é: " + divisao);
    }    
}
