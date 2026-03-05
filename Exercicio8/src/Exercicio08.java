//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite a temperatura em Celsius: ");
        double celcius = entrada.nextDouble();
        double fahrenheit = (celcius * 9/5) + 32;
        double kelvin = celcius + 273.15;
        System.out.println("A temperatura em Fahrenheit é de: " + fahrenheit);
        System.out.println("A temperatura em Kelvin é de: " + kelvin);
    }
}
