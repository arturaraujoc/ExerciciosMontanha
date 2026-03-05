//Nome: Artur Araújo Carvalho
//Matrícula: 1261942987

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe quantos KM foram rodados: ");
        double km = entrada.nextDouble();
        System.out.println("Informe quantos litros de combustível foram gastos: ");
        double litros = entrada.nextDouble();
        double kmPorLitros = km/litros;
        System.out.println("Seu consumo médio é de: " + kmPorLitros + "Km/l");
    }
}
