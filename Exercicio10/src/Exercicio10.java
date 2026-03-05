//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Qual a distancia entra as duas cidades (em KM): ");
        double distancia = entrada.nextDouble();
        System.out.println("Qual a velocidade média do veículo (em Km/h): ");
        double velMedia = entrada.nextDouble();
        double tempo = distancia/velMedia;
        int horas = (int) tempo;
        int minutos = (int) ((tempo - horas) * 60); 
        System.out.println("O tempo estimado da viagem é de: " + horas + "h" + minutos + "minutos");
    }
}
