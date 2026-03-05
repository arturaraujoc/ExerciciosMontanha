//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o preço do produto: ");
        double preco = entrada.nextDouble();
        System.out.println("Informe quanto pagou: ");
        double pago = entrada.nextDouble();
        double troco = pago - preco;
        System.out.printf("Seu troco é de: R$ %.2f", + troco);
    }
}
