import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o raio do círculo: ");
        Double raio = Double.parseDouble(scanner.nextLine());

        Double area = raio * raio * Math.PI;
        System.out.println("Área do círculo: " + Math.round(area));
    }
}
