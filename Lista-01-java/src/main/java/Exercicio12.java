import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de quilômetros rodados: ");
        int quilometrosDirigidos = Integer.parseInt(scanner.nextLine());
        System.out.print("Digite a quantidade de litros de gasolina consumidos: ");
        int litrosGasolina = Integer.parseInt(scanner.nextLine());

        System.out.println("Km/L = " + ((float)quilometrosDirigidos / (float) litrosGasolina));
    }
}
